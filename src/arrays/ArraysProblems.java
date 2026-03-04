package arrays;

import java.util.Arrays;
import java.util.Comparator;

public class ArraysProblems {

    // LeetCode: 121. Best Time to Buy and Sell Stock
    public static int maxProfit(int[] prices) {

        int minValue = prices[0];
        int profit = 0;

        for (int i = 1; i < prices.length; i++) {

            minValue = Math.min(minValue, prices[i]);
            profit = Math.max(profit, (prices[i] - minValue));
        }

        return profit;
    }

    // LeetCode: 169. Majority Element
    public static int majorityElement(int[] nums) {

        // Moors voting algo
        int counter = 0;
        int majority = 0;

        for (int num : nums) {

            if (counter == 0) {

                majority = num;
            }

            if (majority == num) {

                counter++;
            } else {

                counter--;
            }
        }

        return majority;
    }

    // LeetCode: 238. Product of Array Except Self
    public static int[] productExceptSelf(int[] nums) {

        int length = nums.length;
        int[] result = new int[length];

        if (length == 0) return result;

        int product = 1;
        // Prefix sum
        int[] leftProduct = new int[length];
        for (int i = 0; i < length; i++) {

            product *= nums[i];
            leftProduct[i] = product;
        }

        product = 1;
        // Suffix sum
        int[] rightProduct = new int[length];
        for (int i = length - 1; i >= 0; i--) {

            product *= nums[i];
            rightProduct[i] = product;
        }

        //edge case
        result[0] = rightProduct[1];
        result[length - 1] = leftProduct[length - 2];

        for (int i = 1; i < length - 1; i++) {

            result[i] = leftProduct[i - 1] * rightProduct[i + 1];
        }

        return result;
    }

    public static int eraseOverlapIntervals(int[][] intervals) {

        Arrays.sort(intervals, Comparator.comparingInt(o -> o[1]));

        System.out.println("sorted: " + Arrays.deepToString(intervals));

        int removeCount = 0;
        int end = Integer.MIN_VALUE;
        for (int[] interval : intervals) {

            if (interval[0] >= end) {

                end = interval[1];
            } else {

                removeCount++;
            }
        }

        return removeCount;
    }

    public static void main(String[] args) {

        int maxProfit = maxProfit(new int[]{7, 1, 5, 3, 6, 4});
        System.out.println("maxProfit = " + maxProfit);

        int majorityElement = majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2});
        System.out.println("majorityElement = " + majorityElement);

        int[] productExceptSelf = productExceptSelf(new int[]{1, 2, 3, 4});
        System.out.println("Arrays.toString(productExceptSelf) = " + Arrays.toString(productExceptSelf));

        int eraseOverlapIntervals = eraseOverlapIntervals(new int[][]{{1, 2}, {1, 2}, {1, 2}});
        System.out.println("eraseOverlapIntervals = " + eraseOverlapIntervals);

    }
}
