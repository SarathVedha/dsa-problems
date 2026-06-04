package math;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MathProblems {

    // LeetCode: 13. Roman to Integer
    public static int romanToInt(String s) {

        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int ans = 0;
        for (int i = 0; i < s.length(); i++) {

            // last element needs to add no next element compare
            if (i < s.length() - 1 && map.get(s.charAt(i)) < map.get(s.charAt(i + 1))) {

                ans -= map.get(s.charAt(i));
            } else  {

                ans += map.get(s.charAt(i));
            }
        }

        return ans;
    }

    // LeetCode: 50. Pow(x, n)
    public static long myPowNormal(int x, int n) {

        long ans = 1;
        for (int i = 0; i < n; i++) {

            ans *= x;
        }
        return ans;
    }

    public static double myPow(double x, int n) {

        long N = n; // converted to long to handle Integer.MIN_VALUE
        if (N < 0) {

            x = 1 / x; // for negative powers invert x
            N = -N;
        }

        double ans = 1.0;
        while (N > 0) {

            if ((N & 1) == 1) { // check odd or even

                ans *= x;
            }
            x *= x;
            N >>= 1; // right shift by 1 (divide by 2)
        }

        return ans;
    }

    // LeetCode: 7. Reverse Integer
    public static int reverse(int x) {

        int reversed = 0;
        while (x != 0) {

            // int max and min overflow check
            if (reversed > Integer.MAX_VALUE / 10 || reversed < Integer.MIN_VALUE / 10) {

                return 0;
            }

            int digit = x % 10; // get last digit

            reversed *= 10; // multiply with 10
            reversed += digit; // add last digit

            x /= 10; // remove last digit
        }

        return reversed;
    }

    // LeetCode: 9. Palindrome Number
    public static boolean isPalindrome(int x) {

        if (x < 0) {
            return false;
        }

        int temp = x;
        int reversed = 0;
        while (temp != 0) {

            int digit = temp % 10; // get last digit

            reversed *= 10; // multiply with 10
            reversed += digit; // add last digit

            temp /= 10; // remove last digit
        }

        return reversed == x;
    }

    // LeetCode: 204. Count Primes
    public static int countPrimes(int n) {

        if (n < 2) {
            return 0;
        }

        boolean[] isPrime = new boolean[n];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;

        //to populate the prime
        for (int i = 2; i * i < n; i++) {

            if (isPrime[i]) {

                for (int j = i * i; j < n; j += i) {

                    isPrime[j] = false;
                }
            }
        }

        int count = 0;
        for (boolean prime : isPrime) {
            if (prime) {
                count++;
            }
        }

        return count;
    }

    public static int sumOfDigits(int x) {

        int sum = 1;

        while (x != 0) {

            int last = x % 10;
            sum *= last;
            x /= 10;
        }

        return sum;
    }

    public static void main(String[] args) {

        int romanToInt = romanToInt("MCMXCIV");
        System.out.println("romanToInt = " + romanToInt);

        long myPowNormal = myPowNormal(2, 31);
        System.out.println("myPowNormal = " + myPowNormal);
        System.out.println("Integer.MAX_VALUE = " + Integer.MAX_VALUE);

        double myPow = myPow(2.00000, -2);
        System.out.println("myPow = " + myPow);

        int reversed = reverse(-1201);
        System.out.println("reversed = " + reversed);

        boolean palindrome = isPalindrome(121);
        System.out.println("palindrome = " + palindrome);

        int countPrimes = countPrimes(10);
        System.out.println("countPrimes = " + countPrimes);

        int sumDigits = sumOfDigits(123);
        System.out.println(sumDigits);

    }
}
