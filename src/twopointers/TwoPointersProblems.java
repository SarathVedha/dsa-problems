package twopointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TwoPointersProblems {

    public static int[] twoSumReturnValue(int[] nums, int target) {

        Arrays.sort(nums);

        int start = 0;
        int end = nums.length - 1;

        while (start < end) {

            int currentSum = nums[start] + nums[end];
            if (currentSum == target) {

                return new int[]{nums[start], nums[end]};
            } else if (currentSum > target) {

                end--;
            } else {

                start++;
            }
        }

        return new int[]{-1, -1};
    }

    // LeetCode: 15. 3Sum
    public static List<List<Integer>> threeSum(int[] nums) {

        Arrays.sort(nums);
        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i < nums.length - 1; i++) {

            if (i == 0 || nums[i] != nums[i - 1]) {

                // Two Sum
                int target = -nums[i];
                int start = i + 1, end = nums.length - 1;
                while (start < end) {

                    int currentSum = nums[start] + nums[end];
                    if (target == currentSum) {

                        list.add(Arrays.asList(nums[i], nums[start], nums[end]));
                        // move duplicates
                        while (start < end && nums[start] == nums[start + 1]) start++;
                        while (start < end && nums[end] == nums[end - 1]) end--;

                        start++;
                        end--;
                    } else if (currentSum > target) {

                        end--;
                    } else {

                        start++;
                    }
                }
            }
        }

        return list;
    }

    // LeetCode: 977. Squares of a Sorted Array
    public static int[] sortedSquares(int[] nums) {

        int start = 0, end = nums.length - 1;
        int[] array = new int[nums.length];

        // Big - small
        for (int i = nums.length - 1; i >= 0; i--) {

            // The abs() method returns the absolute (positive) value of a number. eg -4 = 4.
            if (Math.abs(nums[start]) > Math.abs(nums[end])) {

                array[i] = nums[start] * nums[start];
                start++;
            } else {

                array[i] = nums[end] * nums[end];
                end--;
            }
        }

        return array;
    }

    // LeetCode: 5. Longest Palindromic Substring
    public static String longestPalindrome(String s) {

        int start = 0, maxLength = 0;
        for (int i = 0; i < s.length(); i++) {

            int len1 = expand(s, i, i);
            int len2 = expand(s, i, (i + 1));
            int len = Math.max(len1, len2);
            if (len > maxLength) {

                start = (i - (len - 1) / 2);
                maxLength = len;
            }
        }

        return s.substring(start, (start + maxLength));
    }

    private static int expand(String s, int left, int right) {

        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {

            left--;
            right++;
        }

        return ((right - left) - 1);
    }

    // LeetCode: 11. Container With Most Water
    public static int maxArea(int[] height) {

        int maxArea = 0;
        int start = 0, end = height.length - 1;

        while (start < end) {

            int currentHeight = Math.min(height[start], height[end]);
            int currentWidth = end - start;
            int currentArea = currentHeight * currentWidth;

            // Max Area
            maxArea = Math.max(maxArea, currentArea);

            if (height[start] < height[end]) {

                start++;
            } else {

                end--;
            }
        }

        return maxArea;
    }

    // LeetCode: 42. Trapping Rain Water
    public static int trap(int[] height) {

        int left = 0, right = height.length - 1;
        int maxLeft = 0, maxRight = 0;
        int result = 0;

        while (left < right) {

            if (height[left] < height[right]) {

                if (height[left] > maxLeft) {

                    maxLeft = height[left];
                } else {

                    result += (maxLeft - height[left]);
                }

                left++;
            } else {

                if (height[right] > maxRight) {

                    maxRight = height[right];
                } else {

                    result += (maxRight - height[right]);
                }

                right--;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] twoSumReturnValue = twoSumReturnValue(new int[]{3, 2, 4}, 7);
        System.out.println("twoSumReturnValue = " + Arrays.toString(twoSumReturnValue));

        List<List<Integer>> threeSum = threeSum(new int[]{-1, 0, 1, 2, -1, -4});
        System.out.println("threeSum = " + threeSum);

        int[] sortedSquares = sortedSquares(new int[]{-4, -1, 0, 3, 10});
        System.out.println("sortedSquares = " + Arrays.toString(sortedSquares));

        String longestPalindrome = longestPalindrome("cbbd");
        System.out.println("longestPalindrome = " + longestPalindrome);

        int maxArea = maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7});
        System.out.println("maxArea = " + maxArea);

        int trap = trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1});
        System.out.println("trap = " + trap);
    }
}
