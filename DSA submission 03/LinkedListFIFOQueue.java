public class LinkedListFIFOQueue {

    private static class Node {
        int data;
        Node next;
        Node(int value) { data = value; }
    }

    private Node front;
    private Node rear;
    private int count;

    public void enqueue(int value) {
        Node node = new Node(value);
        if (isEmpty()) {
            front = node;
        } else {
            rear.next = node;
        }
        rear = node;
        count++;
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        int removed = front.data;
        front = front.next;
        count--;
        if (front == null) rear = null;
        return removed;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        return front.data;
    }

    public boolean isEmpty() { return count == 0; }
    public int size() { return count; }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue: ");
        Node cursor = front;
        while (cursor != null) {
            System.out.print(cursor.data + " -> ");
            cursor = cursor.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedListFIFOQueue queue = new LinkedListFIFOQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.display();
        System.out.println("Peek: " + queue.peek());
        System.out.println("Dequeue: " + queue.dequeue());
        queue.display();
        queue.enqueue(40);
        queue.display();
        System.out.println("Queue Size: " + queue.size());
        System.out.println("Is Empty: " + queue.isEmpty());
    }
}
