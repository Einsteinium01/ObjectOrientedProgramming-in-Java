public class queueimp {
    int [] q;
    int front;
    int rear;
    int size;
    
    public queueimp(int size) {
        this.size = 0;
        this.q = new int[size];
        this.front = -1;
        this.rear = -1;
    }

    public boolean isEmpty() {
        return rear == -1;
    }

    public boolean isFull() {
        return rear == q.length - 1;
    }
    
    public void resize(){
        int[] temp = new int[(int)(q.length * 1.5)+1];
        for(int i=0; i<q.length; i++){
            temp[i] = q[i];
        }
        q = temp;
    }

    public void offer(int data) {
        if (isFull()) {
            System.out.println("Queue overflow");
            resize();
        }
        if (isEmpty()) {
            front = 0; 
        }
        q[++rear] = data;
        size++;
    }
    
    public int poll(){
        if (isEmpty()) {
            System.out.println("Queue underflow");
            return -1;
        }

        int data = q[front++];
        size--;
        return data;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
        return q[front];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        for (int i = front; i <= rear; i++) {
            System.out.println(q[i]);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        queueimp queue = new queueimp(5);
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);
        queue.offer(50);
        queue.display(); 

        System.out.println(queue.poll());
        System.out.println();
        System.out.println(queue.peek());
        System.out.println();
        queue.display();
    }

}
