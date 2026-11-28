public class CircularDoublyLinkedList {

    private static class Node {
        int data;
        Node next;
        Node previous;

        Node(int value) {
            data = value;
        }
    }

    private Node head;
    private Node tail;
    private int count;

    public void insertAtBeginning(int value) {
        Node node = new Node(value);
        if (head == null) {
            head = tail = node;
            node.next = node;
            node.previous = node;
        } else {
            node.next = head;
            node.previous = tail;
            head.previous = node;
            tail.next = node;
            head = node;
        }
        count++;
    }

    public void insertAtEnd(int value) {
        Node node = new Node(value);
        if (tail == null) {
            head = tail = node;
            node.next = node;
            node.previous = node;
        } else {
            node.previous = tail;
            node.next = head;
            tail.next = node;
            head.previous = node;
            tail = node;
        }
        count++;
    }

    public void delete(int value) {
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;
        for (int i = 0; i < count; i++) {
            if (current.data == value) {
                if (count == 1) {
                    head = tail = null;
                } else {
                    current.previous.next = current.next;
                    current.next.previous = current.previous;
                    if (current == head) head = current.next;
                    if (current == tail) tail = current.previous;
                }
                count--;
                return;
            }
            current = current.next;
        }
        System.out.println("Element not found");
    }

    public boolean search(int value) {
        Node current = head;
        for (int i = 0; i < count; i++) {
            if (current.data == value) return true;
            current = current.next;
        }
        return false;
    }

    public void displayForward() {
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        Node current = head;
        System.out.print("Forward: ");
        for (int i = 0; i < count; i++) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("(back to head)");
    }

    public void displayBackward() {
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        Node current = tail;
        System.out.print("Backward: ");
        for (int i = 0; i < count; i++) {
            System.out.print(current.data + " <-> ");
            current = current.previous;
        }
        System.out.println("(back to tail)");
    }

    public int size() { return count; }
    public boolean isEmpty() { return count == 0; }

    public static void main(String[] args) {
        CircularDoublyLinkedList list = new CircularDoublyLinkedList();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.displayForward();
        list.displayBackward();
        list.insertAtBeginning(5);
        list.displayForward();
        list.delete(20);
        list.displayForward();
        System.out.println("Search 30: " + list.search(30));
        System.out.println("List Size: " + list.size());
    }
}
