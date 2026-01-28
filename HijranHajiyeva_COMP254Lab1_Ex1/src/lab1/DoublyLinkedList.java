package lab1;

// Hiji Hajiyeva
// COMP254 Lab1 Exercise 1
// Doubly Linked List with sentinel nodes and concatenate method
public class DoublyLinkedList<E> {

    // Node class for doubly linked list
    // Each node stores data and references to previous and next nodes
    private static class Node<E> {
        E data;
        Node<E> prev, next;

        // Constructor
        Node(E data, Node<E> prev, Node<E> next) {
            this.data = data;
            this.prev = prev;
            this.next = next;
        }
    }

    private Node<E> header;  // Sentinel head node
    private Node<E> trailer; // Sentinel tail node
    private int size = 0;    // Number of elements in the list

    // Constructor initializes empty list with header and trailer
    public DoublyLinkedList() {
        header = new Node<>(null, null, null);
        trailer = new Node<>(null, header, null);
        header.next = trailer;
    }

    // Check if the list is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Add a new element to the end of the list
    public void addLast(E data) {
        Node<E> prev = trailer.prev;             // Previous last node
        Node<E> newNode = new Node<>(data, prev, trailer); // Create new node
        prev.next = newNode;                     // Link previous to new node
        trailer.prev = newNode;                  // Link trailer back
        size++;                                  // Increase size
    }

    // Concatenate another list M to this list L
    // Connects the end of L to the beginning of M
    // Updates trailer and size
    public void concatenate(DoublyLinkedList<E> M) {
        if (M.isEmpty()) return;                 // Nothing to concatenate
        Node<E> lastL = this.trailer.prev;      // Last node of L
        Node<E> firstM = M.header.next;         // First node of M

        lastL.next = firstM;                     // Connect L to M
        firstM.prev = lastL;                     // Link back
        this.trailer = M.trailer;                // Update trailer
        this.size += M.size;                     // Update size
    }

    // Convert list to a string (comma-separated)
    // For testing purposes
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node<E> curr = header.next;
        while (curr != trailer) {
            sb.append(curr.data);
            if (curr.next != trailer) sb.append(" "); // Add space between elements
            curr = curr.next;
        }
        return sb.toString();
    }

    // Main method to test concatenation
    public static void main(String[] args) {
        // Create two doubly linked lists
        DoublyLinkedList<Integer> L = new DoublyLinkedList<>();
        DoublyLinkedList<Integer> M = new DoublyLinkedList<>();

        // Add elements to list L
        L.addLast(1); 
        L.addLast(2);

        // Add elements to list M
        M.addLast(3);
        M.addLast(4);

        // Concatenate M into L
        L.concatenate(M);

        // Print result
        System.out.println("After concatenation:");
        System.out.println(L); // Expected: 1 2 3 4
    }
}
