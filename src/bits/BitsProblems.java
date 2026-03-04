package bits;

import java.util.Arrays;

public class BitsProblems {

    // LeetCode:
    public static int singleNumber(int[] nums) {

        // single unique number only
        int result = 0;
        for (int num : nums) {

            // XOR operator, the same number cancels each other.
            result = result ^ num;
        }

        return result;
    }

    // LeetCode: 338. Counting Bits
    // for each numbers bits how many ones are there return as array
    public static int[] countBits(int n) {

        int[] result = new int[n + 1];

        for (int i = 1; i <= n; i++) {

            // need to check odd of even.
            // even means divide by 2 alone odd means divide by 2 plus 1
//            if (i % 2 == 0) {
            if ((i & 1) == 0) {

//                result[i] = result[i / 2];
                result[i] = result[(i >> 1)];
            } else {

//                result[i] = result[i / 2] + 1;
                result[i] = result[(i >> 1)] + 1;
            }
        }

        return result;
    }

    // LeetCode: 191. Number of 1 Bits
    public static int hammingWeight(int n) {

        int count = 0;
        while (n != 0) {

            count += (n & 1);
//            n = n >> 1;
            n >>= 1;
        }

        return count;
    }

    // 190. Reverse Bits
    public static int reverseBits(int n) {

        int result = 0;

        // 32 bit int
        for (int i = 0; i < 32; i++) {

            result = (result << 1) | (n & 1);
            n >>= 1;
        }

        return result;
    }

    // 268. Missing Number
    public static int missingNumber(int[] nums) {

        int xorNums = 0;
        int xorRange = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {

            xorRange ^= nums[i]; // xor for array elements
            xorRange ^= i; // xor for index
        }

        xorRange ^= n; // include last number in range

        // total xor ^ array xor
        return xorNums ^ xorRange;
    }

    public static void main(String[] args) {

        int singleNumber = singleNumber(new int[]{4, 2, 1, 2, 1});
        System.out.println("singleNumber = " + singleNumber);

        int[] countBits = countBits(5);
        System.out.println("countBits = " + Arrays.toString(countBits));

        int hammingWeight = hammingWeight(5);
        System.out.println("hammingWeight = " + hammingWeight);

        int reverseBits = reverseBits(5);
        System.out.println("reverseBits = " + reverseBits);

        int missingNumber = missingNumber(new int[]{3, 0, 1});
        System.out.println("missingNumber = " + missingNumber);

    }
}
