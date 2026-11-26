public class stack_ll {
    Node head;
    int size;

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    stack_ll() {
        this.head = null;
        this.size = 0;
    }

    void push(int x) {
        Node newNode = new Node(x);
        newNode.next = head;
        head = newNode;
        size++;
    }

    int pop() {
        if (isEmpty()) {
            System.out.println("Stack underflow");
            return -1; // Return -1 to indicate stack is empty
        }
        int data = head.data;
        head = head.next;
        size--;
        return data;
    }

    int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1; // Return -1 to indicate stack is empty
        }
        return head.data;
    }

    int quantity() {
        return size;
    }

    boolean isEmpty() {
        return head == null;     
    }
    
    public static void main(String[] args) {
        stack_ll s = new stack_ll();
        s.push(10);
        s.push(20);
        s.push(30);
        System.out.println("Size of stack: " + s.quantity());
        System.out.println("Top element: " + s.peek());
        System.out.println("Popped element: " + s.pop());
        System.out.println("Size of stack after pop: " + s.quantity());
    }
}