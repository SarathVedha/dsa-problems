package recursion;

import java.util.ArrayList;
import java.util.List;

public class RecursionProblems {

    // LeetCode: 22. Generate Parentheses
    public static List<String> generateParenthesis(int n) {

        List<String> list = new ArrayList<>();
        generate(list, n, 0, 0, "");
        return list;
    }

    private static void generate(List<String> list, int max, int open, int close, String pair) {

        // Base Condition
        if (pair.length() == (max * 2)) {

            list.add(pair);
            return;
        }

        // Calling Open 3 times
        if (open < max) {

            generate(list, max, (open + 1), close, pair.concat("("));
        }

        // Calling close if open greater than close
        if (open > close) {

            generate(list, max, open, (close + 1), pair.concat(")"));
        }
    }

    // LeetCode: 17. Letter Combinations of a Phone Number
    public static List<String> letterCombinations(String digits) {

        List<String> list = new ArrayList<>();

        if (digits == null || digits.isEmpty()) return list;

        String[] map = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

        helper(digits, list, "", map);

        return list;
    }

    private static void helper(String digits, List<String> list, String value, String[] map) {

        // Base Condition
        if (digits.length() == value.length()) {

            list.add(value);
            return;
        }

        // initial time will be first next time second digit
        char pos = digits.charAt(value.length());
        String letters = map[Character.getNumericValue(pos)];

        for (char c : letters.toCharArray()) {

            helper(digits, list, (value + c), map);
        }
    }

    public static void main(String[] args) {

        List<String> generateParenthesis = generateParenthesis(3);
        System.out.println("generateParenthesis = " + generateParenthesis);

        List<String> letterCombinations = letterCombinations("23");
        System.out.println("letterCombinations = " + letterCombinations);
    }
}
