package stack;

import java.util.Stack;

public class MinStack {

    private final Stack<Integer> stack;

    private final Stack<Integer> minStack;

    public MinStack() {

        this.stack = new Stack<>();
        this.minStack = new Stack<>();
    }

    public static void main(String[] args) {

        MinStack minStack = new MinStack();
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        int min = minStack.getMin();// return -3
        System.out.println("min = " + min);
        minStack.pop();
        int top = minStack.top();// return 0
        System.out.println("top = " + top);
        int min1 = minStack.getMin();// return -2
        System.out.println("min1 = " + min1);
    }

    public void push(int val) {

        if (minStack.isEmpty()) {

            minStack.push(val);
        } else {

            if (minStack.peek() < val) {

                minStack.push(minStack.peek());
            } else {

                minStack.push(val);
            }
        }

        stack.push(val);
    }

    public void pop() {

        if (!stack.isEmpty()) {

            stack.pop();
            minStack.pop();
        }
    }

    public int top() {

        return stack.isEmpty() ? 0 : stack.peek();
    }

    public int getMin() {

        return minStack.isEmpty() ? 0 : minStack.peek();
    }
}
