package leetcode;

import java.util.*;

public class LeetCodeProblems {

    // LeetCode: 283. Move Zeroes
    public static int[] moveZeroes(int[] nums) {

        int left = 0;
        for (int right = 0; right < nums.length; right++) {

            if (nums[right] != 0) {

                // swap
                int temp = nums[right];
                nums[right] = nums[left];
                nums[left] = temp;
                left++;
            }

        }

        return nums;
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

    // LeetCode: 977. Squares of a Sorted Array
    public static int[] sortedSquares(int[] nums) {

        for (int i = 0; i < nums.length; i++) {

            nums[i] = nums[i] * nums[i];
        }

        Arrays.sort(nums);
        return nums;
    }

    public static int[] sortedSquaresOptimized(int[] nums) {

        int[] res = new int[nums.length];
        int start = 0;
        int end = nums.length - 1;

        for (int i = nums.length - 1; i >= 0; i--) {

            if (Math.abs(nums[start]) > Math.abs(nums[end])) {

                res[i] = nums[start] * nums[start];
                start++;
            } else {

                res[i] = nums[end] * nums[end];
                end--;
            }
        }

        return res;
    }

    // LeetCode: 179. Largest Number
    public static String largestNumber(int[] nums) {

        String[] array = new String[nums.length];

        for (int i = 0; i < nums.length; i++) array[i] = String.valueOf(nums[i]);

        Arrays.sort(array, (a, b) -> (b + a).compareTo(a + b)); // desc order
        System.out.println("array = " + Arrays.toString(array));

        if (array[0].equals("0")) return "0";

        StringBuilder largest = new StringBuilder();
        for (String s : array) largest.append(s);

        return largest.toString();
    }

    // LeetCode: 1. Two Sum
    public static int[] twoSum(int[] nums, int target) {

        for (int i = 0; i < nums.length - 1; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                if (nums[i] + nums[j] == target) {

                    return new int[]{i, j};
                }
            }
        }

        return new int[]{-1, -1};
    }

    public static int[] twoSumOptimized(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int diff = target - nums[i];
            if (map.containsKey(diff)) {

                return new int[]{map.get(diff), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }

    // LeetCode: 3. Longest Substring Without Repeating Characters
    public static int lengthOfLongestSubstring(String s) {

        Set<Character> hashSet = new HashSet<>();
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            while (hashSet.contains(s.charAt(right))) {

                hashSet.remove(s.charAt(left));
                left++;
            }

            hashSet.add(s.charAt(right));
            maxLength = Math.max(maxLength, (right - left) + 1);
        }

        return maxLength;
    }

    // LeetCode: 39. Combination Sum
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> res = new ArrayList<>();
        findCombinationSum(0, candidates, target, new ArrayList<>(), res);
        return res;
    }

    private static void findCombinationSum(int index, int[] candidates, int target, List<Integer> list, List<List<Integer>> ans) {

        // Base condition
        if (index == candidates.length) {

            if (target == 0) {

                ans.add(new ArrayList<>(list));
            }
            return;
        }

        if (candidates[index] <= target) {

            // Pick it
            list.add(candidates[index]);
            findCombinationSum(index, candidates, (target - candidates[index]), list, ans);
            list.removeLast();
        }

        // not pick it
        findCombinationSum(index + 1, candidates, target, list, ans);
    }

    public static void main(String[] args) {

        int[] moveZeroes = moveZeroes(new int[]{0, 1, 0, 3, 12, 0});
        System.out.println("moveZeroes = " + Arrays.toString(moveZeroes));

        boolean anagram = isAnagram("ab", "ba");
        System.out.println("anagram = " + anagram);

        int[] sortedSquares = sortedSquares(new int[]{-4, -1, 0, 3, 10});
        System.out.println("sortedSquares = " + Arrays.toString(sortedSquares));

        int[] sortedSquaresOptimized = sortedSquaresOptimized(new int[]{-4, -1, 0, 3, 10});
        System.out.println("sortedSquaresOptimized = " + Arrays.toString(sortedSquaresOptimized));

        String largestNumber = largestNumber(new int[]{3, 30, 34, 5, 9});
        System.out.println("largestNumber = " + largestNumber);

        int[] twoSum = twoSum(new int[]{3, 2, 4}, 6);
        System.out.println("twoSum = " + Arrays.toString(twoSum));

        int[] twoSumOptimized = twoSumOptimized(new int[]{3, 2, 4}, 6);
        System.out.println("twoSumOptimized = " + Arrays.toString(twoSumOptimized));

        int lengthOfLongestSubstring = lengthOfLongestSubstring("abcabcbb");
        System.out.println("lengthOfLongestSubstring = " + lengthOfLongestSubstring);

        List<List<Integer>> combinationSum = combinationSum(new int[]{2, 3, 6, 7}, 7);
        System.out.println("combinationSum = " + combinationSum);
    }
}
