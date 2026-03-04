package sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SortingProblems {

    // LeetCode: 88. Merge Sorted Array
    public static int[] merge(int[] nums1, int m, int[] nums2, int n) {

        int i = 0, j = 0, counter = 0;
        int[] res = new int[(m + n)];

        while (i < m && j < n) {

            if (nums1[i] < nums2[j]) {

                res[counter++] = nums1[i++];
            } else {

                res[counter++] = nums2[j++];
            }
        }

        while (i < m) {

            res[counter++] = nums1[i++];
        }

        while (j < n) {

            res[counter++] = nums2[j++];
        }

        return res;
    }

    // LeetCode: 1200. Minimum Absolute Difference
    public static List<List<Integer>> minimumAbsDifference(int[] arr) {

        Arrays.sort(arr);
        List<List<Integer>> list = new ArrayList<>();

        int minDiff = Integer.MAX_VALUE;
        for (int i = 1; i < arr.length; i++) {

            int currentMin = arr[i] - arr[i - 1];
            if (currentMin < minDiff) {

                list.clear();
                minDiff = currentMin;
            }

            if (currentMin == minDiff) {

                list.add(Arrays.asList(arr[i - 1], arr[i]));
            }
        }

        return list;
    }

    // LeetCode: 324. Wiggle Sort II
    public static int[] wiggleSort(int[] nums) {

        Arrays.sort(nums);

        int mid = (nums.length - 1) >> 1;
        int end = nums.length - 1;

        int counter = 0;
        int[] res = new int[nums.length];

        while (mid >= 0 || end > ((nums.length - 1) >> 1)) {

            if ((counter & 1) == 0) {

                res[counter++] = nums[mid--];
            } else {

                res[counter++] = nums[end--];
            }
        }

        return res;
    }

    // LeetCode: 75. Sort Colors
    public static int[] sortColors(int[] nums) {

        int redCount = 0;
        int whiteCount = 0;
        int blueCount = 0;

        for (int num : nums) {

            if (num == 0) {

                redCount++;
            } else if (num == 1) {

                whiteCount++;
            } else {

                blueCount++;
            }
        }

        int counter = 0;
        for (int i = 0; i < redCount; i++) {

            nums[counter++] = 0;
        }

        for (int i = 0; i < whiteCount; i++) {

            nums[counter++] = 1;
        }

        for (int i = 0; i < blueCount; i++) {

            nums[counter++] = 2;
        }

        return nums;
    }

    public static int[] sortColorsUsingThreePointers(int[] nums) {

        int start = 0, mid = 0, end = nums.length - 1;

        while (mid <= end) {

            if (nums[mid] == 2) {

                // swap to end
                int temp = nums[end];
                nums[end] = nums[mid];
                nums[mid] = temp;
                end--;
            } else if (nums[mid] == 0) {

                // swap to start
                int temp = nums[start];
                nums[start] = nums[mid];
                nums[mid] = temp;
                start++;
                mid++;
            } else {

                mid++;
            }
        }

        return nums;
    }

    // LeetCode: 41. First Missing Positive
    public static int firstMissingPositive(int[] nums) {

        // Cyclic Sort
        int i = 0;
        while (i < nums.length) {

            int correctIndex = (nums[i] - 1); // value - 1 = index eg: (1 - 1) = 0 is index for 1
            if (nums[i] > 0 && nums[i] <= nums.length && nums[i] != nums[correctIndex]) {

                // swap
                int temp = nums[correctIndex];
                nums[correctIndex] = nums[i];
                nums[i] = temp;
            } else {

                i++;
            }
        }

        for (int index = 0; index < nums.length; index++) {

            if (nums[index] != (index + 1)) {

                return (index + 1);
            }
        }

        return (nums.length - 1);
    }

    // LeetCode: 268. Missing Number
    public static int missingNumber(int[] nums) {

        // Cyclic Sort
        int i = 0;
        while (i < nums.length) {

            int correctIndex = nums[i]; // Note cyclic starting from 0
            if (nums[i] >= 0 && nums[i] < nums.length && nums[i] != nums[correctIndex]) {

                // swap
                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;
            } else {

                i++;
            }
        }

        for (int index = 0; index < nums.length; index++) {

            if (nums[index] != index) {

                return index;
            }
        }

        return nums.length;
    }

    public static void main(String[] args) {

        int[] merge = merge(new int[]{1, 2, 3, 0, 0, 0}, 3, new int[]{2, 5, 6}, 3);
        System.out.println("merge = " + Arrays.toString(merge));

        List<List<Integer>> minimumAbsDifference = minimumAbsDifference(new int[]{3, 8, -10, 23, 19, -4, -14, 27});
        System.out.println("minimumAbsDifference = " + minimumAbsDifference);

        int[] wiggleSort = wiggleSort(new int[]{1, 1, 2, 1, 2, 2, 1});
        System.out.println("wiggleSort = " + Arrays.toString(wiggleSort));

        int[] sortColors = sortColors(new int[]{2, 0, 2, 1, 1, 0});
        System.out.println("sortColors = " + Arrays.toString(sortColors));

        int[] sortColorsUsingThreePointers = sortColorsUsingThreePointers(new int[]{2, 0, 2, 1, 1, 0});
        System.out.println("sortColorsUsingThreePointers = " + Arrays.toString(sortColorsUsingThreePointers));

        int firstMissingPositive = firstMissingPositive(new int[]{3, 4, -1, 1});
        System.out.println("firstMissingPositive = " + firstMissingPositive);

        int missingNumber = missingNumber(new int[]{3, 0, 1});
        System.out.println("missingNumber = " + missingNumber);
    }
}
