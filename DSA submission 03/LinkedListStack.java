public class LinkedListStack {

    private static class Node {
        int data;
        Node next;
        Node(int value, Node link) {
            data = value;
            next = link;
        }
    }

    private Node top;
    private int count;

    public void push(int value) {
        top = new Node(value, top);
        count++;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        int removed = top.data;
        top = top.next;
        count--;
        return removed;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }

    public boolean isEmpty() { return count == 0; }
    public int size() { return count; }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Stack: ");
        Node cursor = top;
        while (cursor != null) {
            System.out.print(cursor.data + " -> ");
            cursor = cursor.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedListStack stack = new LinkedListStack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();
        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        stack.display();
        System.out.println("Stack Size: " + stack.size());
        System.out.println("Is Empty: " + stack.isEmpty());
    }
}
