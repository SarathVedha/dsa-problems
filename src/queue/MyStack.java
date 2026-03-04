package queue;

import java.util.LinkedList;
import java.util.Queue;

public class MyStack {

    private final Queue<Integer> queue;

    public MyStack() {

        this.queue = new LinkedList<>();
    }

    public void push(int x) {

        // getting previous size of queue
        int size = queue.size();

        queue.offer(x);

        for (int i = 0; i < size; i++) {

            queue.offer(queue.poll());
        }
    }

    public int pop() {

        return queue.isEmpty() ? 0 : queue.poll();
    }

    public int top() {

        return queue.isEmpty() ? 0 : queue.peek();
    }

    public boolean empty() {

        return queue.isEmpty();
    }

    public static void main(String[] args) {

        MyStack myStack = new MyStack();
        myStack.push(1);
        myStack.push(2);
        System.out.println("myStack.top() = " + myStack.top()); // return 2
        System.out.println("myStack.pop() = " + myStack.pop()); // return 2
        System.out.println("myStack.empty() = " + myStack.empty()); // return False

    }
}
