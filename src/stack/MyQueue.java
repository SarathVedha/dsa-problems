package stack;

import java.util.Stack;

public class MyQueue {

    private final Stack<Integer> first;

    private final Stack<Integer> second;

    public MyQueue() {

        this.first = new Stack<>();
        this.second = new Stack<>();
    }

    public void push(int x) {

        first.push(x);
    }

    public int pop() {

        while (!first.isEmpty()) {

            second.push(first.pop());
        }

        Integer pop = second.pop();

        while (!second.isEmpty()) {

            first.push(second.pop());
        }

        return pop;
    }

    public int peek() {

        while (!first.isEmpty()) {

            second.push(first.pop());
        }

        Integer peek = second.peek();

        while (!second.isEmpty()) {

            first.push(second.pop());
        }

        return peek;
    }

    public boolean empty() {

        return first.isEmpty() && second.empty();
    }

    public static void main(String[] args) {

        MyQueue myQueue = new MyQueue();
        myQueue.push(1); // queue is: [1]
        myQueue.push(2); // queue is: [1, 2] (leftmost is front of the queue)
        System.out.println("myQueue.peek() = " + myQueue.peek()); // return 1
        System.out.println("myQueue.pop() = " + myQueue.pop()); // return 1, queue is [2]
        System.out.println("myQueue.empty() = " + myQueue.empty()); // return false
    }
}
