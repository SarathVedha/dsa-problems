package queue;

// LeetCode: 622. Design Circular Queue
public class MyCircularQueue {

    private final int[] queue;

    private final int capacity;

    private int front;

    private int rear;

    private int size;

    public MyCircularQueue(int k) {

        this.queue = new int[k];
        this.front = -1;
        this.rear = -1;
        this.size = 0;
        this.capacity = k;
    }

    public boolean enQueue(int value) {

        if (isFull()) {

            return false;
        }

        // If First Value
        if (isEmpty()) {

            front = 0;
            rear = 0;
        } else {

            rear = (rear + 1) % capacity;
        }

        queue[rear] = value;
        size++;

        return true;
    }

    public boolean deQueue() {

        if (isEmpty()) {

            return false;
        }

        if (front == rear) {

            front = -1;
            rear = -1;
        } else {

            front = (front + 1) % capacity;
        }

        size--;

        return true;
    }

    public int Front() {

        return isEmpty() ? -1 : queue[front];
    }

    public int Rear() {

        return isEmpty() ? -1 : queue[rear];
    }

    public boolean isEmpty() {

        return size == 0;
    }

    public boolean isFull() {

        return size == capacity;
    }

    public static void main(String[] args) {

        MyCircularQueue myCircularQueue = new MyCircularQueue(3);

        System.out.println("myCircularQueue.enQueue(1) = " + myCircularQueue.enQueue(1));
        System.out.println("myCircularQueue.enQueue(2) = " + myCircularQueue.enQueue(2));
        System.out.println("myCircularQueue.enQueue(3) = " + myCircularQueue.enQueue(3));
        System.out.println("myCircularQueue.enQueue(4) = " + myCircularQueue.enQueue(4));
        System.out.println("myCircularQueue.Rear() = " + myCircularQueue.Rear());
        System.out.println("myCircularQueue.isFull() = " + myCircularQueue.isFull());
        System.out.println("myCircularQueue.deQueue() = " + myCircularQueue.deQueue());
        System.out.println("myCircularQueue.enQueue(4) = " + myCircularQueue.enQueue(4));
        System.out.println("myCircularQueue.Rear() = " + myCircularQueue.Rear());
        System.out.println("myCircularQueue.isEmpty() = " + myCircularQueue.isEmpty());
        System.out.println("myCircularQueue.Front() = " + myCircularQueue.Front());

    }
}
