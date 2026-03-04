package strings;

import java.util.Arrays;

public class StringsProblems {

    public static String reverse(String string) {

        String reversed = "";
        int length = string.length() - 1;
        for (int i = length; i >= 0; i--) {

            // String immutable so every time creates new objects
            reversed += string.charAt(i);
        }

        return reversed;
    }

    public static String reverseOptimized(String string) {

        // String builder creates once's
        StringBuilder reversed = new StringBuilder();
        int length = string.length() - 1;
        for (int i = length; i >= 0; i--) {

            reversed.append(string.charAt(i));
        }

        return reversed.toString();
    }

    public static String buildInReverse(String string) {

        return new StringBuilder(string).reverse().toString();
    }

    public static boolean isSameString(String str1, String str2) {

        int length1 = str1.length();
        int length2 = str2.length();

        if (length1 != length2) {

            return false;
        } else {

            for (int i = 0; i < length1; i++) {

                if (str1.charAt(i) != str2.charAt(i)) {

                    return false;
                }
            }
        }

        return true;
    }

    public static boolean isSameStringBuildInMethod(String str1, String str2) {

        return str1.equals(str2);
    }

    public static String sortStringChars(String string) {

        char[] charArray = string.toCharArray();
        int length = charArray.length;

        // bubble sort
        for (int i = 1; i < length; i++) {

            for (int j = 0; j < (length - i); j++) {

                if (charArray[j] > charArray[j + 1]) {

                    // swap
                    char temp = charArray[j];
                    charArray[j] = charArray[j + 1];
                    charArray[j + 1] = temp;
                }
            }
        }

        return new String(charArray);
    }

    public static String sortStringCharsBuildInMethod(String str) {

        char[] charArray = str.toCharArray();
        Arrays.sort(charArray);
        return String.valueOf(charArray);
    }

    public static String stringConcat(String str, String str2) {

        return str + " " + str2;
    }

    public static String stringConcatBuildInMethod(String str, String str2) {

        return str.concat(" ").concat(str2);
    }

    public static String stringConcatOptimal(String str, String str2) {

        return str + " " + str2;
    }

    public static int countCharInString(String str, char ch) {

        int count = 0;
        for (char c : str.toCharArray()) {
            if (c == ch) {
                count++;
            }
        }

        return count;
    }

    public static String removeCharInStringBuildInMethod(String str, char c) {

        return str.replace(String.valueOf(c), "");
    }

    public static String removeCharInStringOptimal(String str, char c) {

        StringBuilder stringBuilder = new StringBuilder();
        for (char c1 : str.toCharArray()) {

            if (c1 != c) {

                stringBuilder.append(c1);
            }
        }

        return stringBuilder.toString();
    }

    // LeetCode: 2129. Capitalize the Title
    public static String capitalizeTitle(String title) {

        char[] charArray = title.toCharArray();
        int length = charArray.length;

        for (int i = 0; i < length; i++) {

            int firstIndex = i;
            while (i < length && charArray[i] != ' ') {

                charArray[i] = Character.toLowerCase(charArray[i]);
                i++;
            }

            if ((i - firstIndex) > 2) {

                charArray[firstIndex] = Character.toUpperCase(charArray[firstIndex]);
            }
        }

//        int i = 0;
//        while (i < length) {
//
//            int firstIndex = i;
//            while (i < length && charArray[i] != ' ') {
//
//                charArray[i] = Character.toLowerCase(charArray[i]);
//                i++;
//            }
//
//            if ((i - firstIndex) > 2) {
//
//                charArray[firstIndex] = Character.toUpperCase(charArray[firstIndex]);
//            }
//            i++;
//        }

        return String.valueOf(charArray);
    }

    // LeetCode: 125. Valid Palindrome
    public static boolean isPalindrome(String string) {

        StringBuilder stringBuilder = new StringBuilder();
        for (char ch : string.toCharArray()) {

            if (Character.isLetterOrDigit(ch)) {

                stringBuilder.append(Character.toLowerCase(ch));
            }
        }

        String temp = stringBuilder.toString(); // only alphanumeric
        System.out.println("temp = " + temp);

        // check palindrome
        int start = 0;
        int end = temp.length() - 1;
        while (start < end) {

            if (temp.charAt(start) != temp.charAt(end)) {

                return false;
            }
            start++;
            end--;
        }

        return true;
    }

    // LeetCode: 151. Reverse Words in a String
    public static String reverseWords(String s) {

        StringBuilder stringBuilder = new StringBuilder();
        int length = s.length();
        int i = 0;

        // Using Two Pointers
        while (i < length) {

            // skipping space moving to words
            while (i < length && s.charAt(i) == ' ') {
                i++;
            }

            if (i >= length) {
                break;
            }

            // skipping words moving to space
            int j = i + 1;
            while (j < length && s.charAt(j) != ' ') {
                j++;
            }

            String substring = s.substring(i, j);
            if (stringBuilder.isEmpty()) {

                stringBuilder.append(substring);
            } else {

                // inserting at first
                stringBuilder.insert(0, substring.concat(" "));
            }

            i = j + 1;
        }

        return stringBuilder.toString();
    }

    // LeetCode: 443. String Compression
    public static int compress(char[] chars) {

        int index = 0;
        int count = 0;

        for (int i = 0; i < chars.length; i++) {

            count++;
            if ((i + 1) == chars.length || chars[i] != chars[i + 1]) {

                chars[index++] = chars[i];
                if (count != 1) {

                    for (char c : String.valueOf(count).toCharArray()) {

                        chars[index++] = c;
                    }
                }
                count = 0;
            }
        }

        return index;
    }

    // LeetCode: 917. Reverse Only Letters
    public static String reverseOnlyLetters(String s) {

        int start = 0;
        char[] charArray = s.toCharArray();
        int end = charArray.length - 1;

        while (start < end) {

            if (Character.isAlphabetic(charArray[start]) && Character.isAlphabetic(charArray[end])) {

                // swap
                char temp = charArray[start];
                charArray[start] = charArray[end];
                charArray[end] = temp;
                start++;
                end--;
            } else {

                if (!Character.isAlphabetic(charArray[start])) {
                    start++;
                } else {
                    end--;
                }
            }
        }

        return String.valueOf(charArray);
    }

    // LeetCode: 14. Longest Common Prefix
    public static String longestCommonPrefix(String[] str) {

        if (str.length < 2) {

            return "";
        }

        Arrays.sort(str);
        StringBuilder stringBuilder = new StringBuilder();

        String first = str[0];
        String last = str[str.length - 1];
        int length = Math.min(first.length(), last.length());
        for (int i = 0; i < length; i++) {

            if (first.charAt(i) == last.charAt(i)) {
                stringBuilder.append(first.charAt(i));
            } else {
                break;
            }
        }

        return String.valueOf(stringBuilder);
    }

    public static String longestCommonPrefixOptimal(String[] str) {

        if (str.length < 2) {

            return "";
        }

        String prefix = str[0];
        for (int i = 1; i < str.length; i++) {

            while (str[i].indexOf(prefix) != 0) {

                // removing last char
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }

        return prefix;
    }

    // LeetCode: 409. Longest Palindrome
    public static int longestPalindrome(String s) {

        int[] asciiHash = new int[128];
        char[] charArray = s.toCharArray();

        for (char c : charArray) {

            asciiHash[c]++;
        }

        boolean flag = false;
        int count = 0;

        for (int hash : asciiHash) {

            if (hash % 2 == 0) {

                count += (hash / 2);
            } else {

                flag = true;
                count += (hash - 1) / 2;
            }
        }

        return flag ? (count * 2) + 1 : (count * 2);
    }

    // LeetCode: 8. String to Integer (atoi) -> Array to integer in c++
    public static int myAtoi(String s) {

        if (s == null || s.isBlank()) {

            return 0;
        }

        int index = 0;
        int result = 0;
        int sign = 1;

        // skipping leading spaces
        while (index < s.length() && s.charAt(index) == ' ') {

            index++;
        }

        // identify the sign
        if (index < s.length() && s.charAt(index) == '+' || s.charAt(index) == '-') {

            sign = s.charAt(index) == '+' ? 1 : -1;
            index++;
        }

        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MAX_VALUE / 10);
        System.out.println(Integer.MAX_VALUE % 10);

        // check if the current char is digits
        while (index < s.length() && s.charAt(index) >= '0' && s.charAt(index) <= '9') {

            // Rounding to max integer value check
            if ((result > Integer.MAX_VALUE / 10) ||
                    (result == Integer.MAX_VALUE / 10 && (s.charAt(index) - '0') > Integer.MAX_VALUE % 10)) {

                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            // Adding the numbers
            result = (result * 10) + (s.charAt(index) - '0');
            index++;
        }

        return (result * sign);
    }

    // LeetCode: 242. Valid Anagram
    public static boolean isAnagram(String s, String t) {

        int[] counts = new int[26];

        for (char c : s.toCharArray()) {

            counts[(c - 'a')]++;
        }

        for (char c : t.toCharArray()) {

            counts[(c - 'a')]--;
        }

        for (int count : counts) {

            if (count != 0) {

                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        String reversed = reverse("Sarath");
        System.out.println("reversed = " + reversed);

        String reverseOptimized = reverseOptimized("Vedha");
        System.out.println("reverseOptimized = " + reverseOptimized);

        String buildInReverse = buildInReverse("Mass");
        System.out.println("buildInReverse = " + buildInReverse);

        boolean sameString = isSameString("Sarath", "Sarath");
        System.out.println("sameString = " + sameString);

        boolean sameStringBuildInMethod = isSameStringBuildInMethod("Vedha", "Vedha");
        System.out.println("sameStringBuildInMethod = " + sameStringBuildInMethod);

        String sortStringChars = sortStringChars("adcb");
        System.out.println("sortStringChars = " + sortStringChars);

        String sortStringCharsBuildInMethod = sortStringCharsBuildInMethod("adcb");
        System.out.println("sortStringCharsBuildInMethod = " + sortStringCharsBuildInMethod);

        String stringConcat = stringConcat("Hello", "Vedha");
        System.out.println("stringConcat = " + stringConcat);

        String stringConcatBuildInMethod = stringConcatBuildInMethod("Hello", "Vedha");
        System.out.println("stringConcatBuildInMethod = " + stringConcatBuildInMethod);

        String stringConcatOptimal = stringConcatOptimal("Hello", "Vedha");
        System.out.println("stringConcatOptimal = " + stringConcatOptimal);

        int countCharInString = countCharInString("abcdab", 'a');
        System.out.println("countCharInString = " + countCharInString);

        String removeCharInStringBuildInMethod = removeCharInStringBuildInMethod("Vedha", 'V');
        System.out.println("removeCharInStringBuildInMethod = " + removeCharInStringBuildInMethod);

        String removeCharInStringOptimal = removeCharInStringOptimal("Vedha", 'V');
        System.out.println("removeCharInStringOptimal = " + removeCharInStringOptimal);

        String capitalizeTitle = capitalizeTitle("First leTTeR of EACH Word");
        System.out.println("capitalizeTitle = " + capitalizeTitle);

        boolean palindrome = isPalindrome("A man, a plan, a canal: Panama");
        System.out.println("palindrome = " + palindrome);

        String reverseWords = reverseWords("the sky is blue");
        System.out.println("reverseWords = " + reverseWords);

        char[] chars = {'a', 'a', 'b', 'b', 'c', 'c', 'c'};
        int compress = compress(chars);
        System.out.println("compress = " + compress);
        System.out.println("chars = " + Arrays.toString(chars));

        String reverseOnlyLetters = reverseOnlyLetters("Test1ng-Leet=code-Q!");
        System.out.println("reverseOnlyLetters = " + reverseOnlyLetters);

        String longestCommonPrefix = longestCommonPrefix(new String[]{"flower", "flow", "flight" });
        System.out.println("longestCommonPrefix = " + longestCommonPrefix);

        String longestCommonPrefixOptimal = longestCommonPrefixOptimal(new String[]{"flower", "flow", "flight" });
        System.out.println("longestCommonPrefixOptimal = " + longestCommonPrefixOptimal);

        int longestPalindrome = longestPalindrome("abccccdd");
        System.out.println("longestPalindrome = " + longestPalindrome);

        int myAtoi = myAtoi(" -042");
        System.out.println("myAtoi = " + myAtoi);

        boolean anagram = isAnagram("anagram", "nagaram");
        System.out.println("anagram = " + anagram);
    }
}
