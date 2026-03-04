package stack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Stack;

public class StackProblems {

    // LeetCode: 20. Valid Parentheses
    public static boolean isValid(String s) {

        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {

            if (c == '(' || c == '{' || c == '[') {

                stack.push(c);
            } else {

                if (!stack.isEmpty() && ((c == ')' && stack.peek() == '(')
                        || (c == '}' && stack.peek() == '{') || (c == ']' && stack.peek() == '['))) {

                    stack.pop();
                } else {

                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static boolean isValidNew(String s) {

        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {

            if (c == '(') {

                stack.push(')');
            } else if (c == '{') {

                stack.push('}');
            } else if (c == '[') {

                stack.push(']');
            } else if (stack.isEmpty() || stack.pop() != c) {

                return false;
            }
        }

        return stack.isEmpty();
    }

    // LeetCode: 394. Decode String
    public static String decodeString(String s) {

        Stack<String> stack = new Stack<>();

        for (char c : s.toCharArray()) {

            if (c != ']') {

                stack.push(String.valueOf(c));
            } else {

                StringBuilder str = new StringBuilder();
                while (!stack.isEmpty() && !stack.peek().equals("[")) {

                    str.insert(0, stack.pop());
                }

                stack.pop(); // remove "["

                StringBuilder num = new StringBuilder();
                while (!stack.isEmpty() && Character.isDigit(stack.peek().charAt(0))) {

                    num.insert(0, stack.pop());
                }

                // Repeating
                String repeat = str.toString().repeat(Integer.parseInt(num.toString()));
                stack.push(repeat);
            }
        }

        StringBuilder ans = new StringBuilder();
        for (String string : stack) {

            ans.append(string);
        }

        return ans.toString();
    }

    // LeetCode: 150. Evaluate Reverse Polish Notation
    public static int evalRPN(String[] tokens) {

        Stack<Integer> stack = new Stack<>();
        for (String token : tokens) {

            switch (token) {

                // math expression means pop recent two values in stack and eval,
                // digits means add it in stack
                case "+" -> {

                    Integer num1 = stack.pop();
                    Integer num2 = stack.pop();

                    stack.push((num2 + num1));
                }
                case "-" -> {

                    Integer num1 = stack.pop();
                    Integer num2 = stack.pop();

                    stack.push((num2 - num1));
                }
                case "*" -> {

                    Integer num1 = stack.pop();
                    Integer num2 = stack.pop();

                    stack.push((num2 * num1));
                }
                case "/" -> {

                    Integer num1 = stack.pop();
                    Integer num2 = stack.pop();

                    stack.push((num2 / num1));
                }
                default -> stack.push(Integer.parseInt(token));
            }
        }

        return stack.isEmpty() ? 0 : stack.pop();
    }

    // LeetCode: 32. Longest Valid Parentheses
    public static int longestValidParentheses(String s) {

        int max = 0, left = -1;
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {

                stack.push(i);
            } else {

                if (stack.isEmpty()) {

                    left = i;
                } else {

                    stack.pop();
                    if (stack.isEmpty()) {

                        max = Math.max(max, (i - left));
                    } else {

                        max = Math.max(max, (i - stack.peek()));
                    }
                }
            }
        }

        return max;
    }

    // LeetCode: 224. Basic Calculator
    public static int calculate(String s) {

        int num = 0, sign = 1, result = 0;
        Stack<Integer> stack = new Stack<>();

        for (char c : s.toCharArray()) {

            if (Character.isDigit(c)) {

                num = (num * 10) + (c - '0'); // for num is (22 + 22)
            } else if (c == '+' || c == '-') {

                result += sign * num; // sig means add existing value
                num = 0;
                sign = c == '+' ? 1 : -1; // updating sign
            } else if (c == '(') {

                stack.push(result); // push previous value
                stack.push(sign); // push previous sign

                // updating value to default because ( open brackets
                result = 0;
                sign = 1;
            } else if (c == ')') {

                result += sign * num;
                num = 0;

                // updating the results with previous values
                result *= stack.pop(); // previous sign
                result += stack.pop(); // previous value
            }
        }

        result += sign * num;

        return result;
    }

    // GFG: Next Greater Element
    public static ArrayList<Integer> nextLargerElement(int[] arr) {

        ArrayList<Integer> list = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();

        for (int i = arr.length - 1; i >= 0; i--) {

            if (!stack.isEmpty() && arr[i] < stack.peek()) {

                list.addFirst(stack.peek());
            } else {

                while (!stack.isEmpty() && arr[i] > stack.peek()) {

                    stack.pop();
                }

                if (stack.isEmpty()) {

                    list.addFirst(-1);
                } else {

                    list.addFirst(stack.peek());
                }
            }

            stack.push(arr[i]);
        }

        return list;
    }

    public static ArrayList<Integer> nextLargerElementOptimized(int[] arr) {

        Stack<Integer> stack = new Stack<>();
        // Same length of array with default -1 values
        ArrayList<Integer> list = new ArrayList<>(Collections.nCopies(arr.length, -1));
        System.out.println("list = " + list);

        for (int i = arr.length - 1; i >= 0; i--) {

            while (!stack.isEmpty() && stack.peek() <= arr[i]) {

                stack.pop();
            }

            if (stack.isEmpty()) {

                list.set(i, -1);
            } else {

                list.set(i, stack.peek());
            }

            stack.push(arr[i]);
        }

        return list;
    }

    // LeetCode: 739. Daily Temperatures
    public static int[] dailyTemperatures(int[] temperatures) {

        int[] arr = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();

        for (int i = temperatures.length - 1; i >= 0; i--) {

            while (!stack.isEmpty() && temperatures[stack.peek()] <= temperatures[i]) {

                stack.pop();
            }

            if (!stack.isEmpty()) {

                arr[i] = (stack.peek() - i);
            }

            stack.push(i);
        }

        return arr;
    }

    // LeetCode: 84. Largest Rectangle in Histogram
    public static int largestRectangleArea(int[] heights) {

        int[] previousSmallerElements = previousSmallerElements(heights);
        int[] nextSmallerElements = nextSmallerElements(heights);
        int max = 0;

        for (int i = 0; i < heights.length; i++) {

            int width = nextSmallerElements[i] - previousSmallerElements[i] - 1;
            int area = heights[i] * width;

            max = Math.max(max, area);
        }

        return max;
    }

    private static int[] previousSmallerElements(int[] heights) {

        int[] res = new int[heights.length];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < heights.length; i++) {

            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {

                stack.pop();
            }

            res[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        return res;
    }

    private static int[] nextSmallerElements(int[] heights) {

        int[] res = new int[heights.length];
        Stack<Integer> stack = new Stack<>();

        for (int i = heights.length - 1; i >= 0; i--) {

            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {

                stack.pop();
            }

            res[i] = stack.isEmpty() ? heights.length : stack.peek();
            stack.push(i);
        }

        return res;
    }

    // LeetCode: 844. Backspace String Compare
    public static boolean backspaceCompare(String s, String t) {

        Stack<Character> stack1 = new Stack<>();
        for (int i = 0; i < s.length(); i++) {

            if ('#' == s.charAt(i)) {

                if (!stack1.isEmpty()) {

                    stack1.pop();
                }
            } else {

                stack1.push(s.charAt(i));
            }
        }

        Stack<Character> stack2 = new Stack<>();
        for (int i = 0; i < t.length(); i++) {

            if ('#' == t.charAt(i)) {

                if (!stack2.isEmpty()) {

                    stack2.pop();
                }
            } else {

                stack2.push(t.charAt(i));
            }
        }

        StringBuilder s1 = new StringBuilder();
        while (!stack1.isEmpty()) {

            s1.append(stack1.pop());
        }

        StringBuilder s2 = new StringBuilder();
        while (!stack2.isEmpty()) {

            s2.append(stack2.pop());
        }

        return s1.compareTo(s2) == 0;
    }

    public static boolean backspaceCompareOptimized(String s, String t) {

        return getBackSpace(s).equals(getBackSpace(t));
    }

    public static String getBackSpace(String val) {

        StringBuilder stringBuilder = new StringBuilder();

        for (char c : val.toCharArray()) {

            if ('#' == c) {

                if (!stringBuilder.isEmpty()) {

                    stringBuilder.deleteCharAt(stringBuilder.length() - 1);
                }
            } else {

                stringBuilder.append(c);
            }
        }

        return stringBuilder.toString();
    }

    public static void main(String[] args) {

        boolean valid = isValid("(){}");
        System.out.println("valid = " + valid);

        boolean validNew = isValidNew("(){}");
        System.out.println("validNew = " + validNew);

        String decodeString = decodeString("2[abc]3[cd]ef");
        System.out.println("decodeString = " + decodeString);

        int evalRPN = evalRPN(new String[]{"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"});
        System.out.println("evalRPN = " + evalRPN);

        int longestValidParentheses = longestValidParentheses(")()())");
        System.out.println("longestValidParentheses = " + longestValidParentheses);

        int calculate = calculate("");
        System.out.println("calculate = " + calculate);

        ArrayList<Integer> nextLargerElement = nextLargerElement(new int[]{1, 3, 2, 4});
        System.out.println("nextLargerElement = " + nextLargerElement);

        ArrayList<Integer> nextLargerElementOptimized = nextLargerElementOptimized(new int[]{1, 3, 2, 4});
        System.out.println("nextLargerElementOptimized = " + nextLargerElementOptimized);

        int[] dailyTemperatures = dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73});
        System.out.println("dailyTemperatures = " + Arrays.toString(dailyTemperatures));

        int largestRectangleArea = largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3});
        System.out.println("largestRectangleArea = " + largestRectangleArea);

        boolean backspaceCompare = backspaceCompare("ab#c", "ad#c");
        System.out.println("backspaceCompare = " + backspaceCompare);

        boolean backspaceCompareOptimized = backspaceCompareOptimized("ab#c", "ad#c");
        System.out.println("backspaceCompareOptimized = " + backspaceCompareOptimized);
    }
}

