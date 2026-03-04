package dynamicprograming;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class DynamicProgramingProblems {

    // LeetCode: 509. Fibonacci Number
    public static int fibNormal(int n) {

        // Normal Using Recursion
        if (n <= 1) return n;
        return fibNormal(n - 1) + fibNormal(n - 2);
    }

    // Using DP Memoization means caching
    private static final Map<Integer, Integer> memo = new HashMap<>();
    public static int fibMemo(int n) {

        if (n <= 1) return n;
        if (memo.containsKey(n)) return memo.get(n);

        int res = fibMemo(n - 1) + fibMemo(n - 2);
        memo.put(n, res);
        return res;
    }

    // Using DP Tabulation
    public static int fibTab(int n) {

        if (n <= 1) return n;

        // Table Array
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {

            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    // Using DP Optimization
    public static int fibOpt(int n) {

        if (n <= 1) return n;

        int past = 0;
        int prev = 1;
        int curr = 1;
        for (int i = 2; i <= n; i++) {

             curr = prev + past;
             past = prev;
             prev = curr;
        }

        return curr;
    }

    // LeetCode: 91. Decode Ways
    public static int numDecodings(String s) {

        Integer[] dp = new Integer[s.length()];
        return helper(0, s, dp);
    }

    private static int helper(int i, String s, Integer[] dp) {

        if (i == s.length()) return 1;
        if (s.charAt(i) == '0') return 0;
        if (dp[i] != null) return dp[i];

        int ways = helper(i + 1, s, dp); // pick 1 chars
        if (i + 1 < s.length() && Integer.parseInt(s.substring(i, i + 2)) <= 26) {

            ways += helper(i + 2, s, dp); // pick 2 chars
        }

        return dp[i] = ways;
    }

    // LeetCode: 152. Maximum Product Subarray
    /* A subarray of an array is a contiguous part of that array. It is formed by selecting a range of elements from the original array without skipping any elements, and the relative order of the elements is preserved.
Example:
Consider the array [1, 2, 3, 4].
Its non-empty subarrays include:
[1]
[2]
[3]
[4]
[1, 2]
[2, 3]
[3, 4]
[1, 2, 3]
[2, 3, 4]
[1, 2, 3, 4]
     */
    public static int maxProduct(int[] nums) {

        int n = nums.length;
        int prefix = 1, suffix = 1, maxProduct = nums[0];

        for (int i = 0; i < n; i++) {

            prefix = (prefix == 0 ? 1 : prefix) * nums[i];
            suffix = (suffix == 0 ? 1 : suffix) * nums[n - 1 - i];
            maxProduct = Math.max(maxProduct, Math.max(prefix, suffix));
        }

        return maxProduct;
    }

    // LeetCode: 198. House Robber
    public static int rob(int[] nums) {

        int[] dp = new int[nums.length]; // for memo caching
        Arrays.fill(dp, -1);

        return helper(nums, nums.length - 1, dp);
    }

    private static int helper(int[] nums, int index, int[] dp) {

        if (index < 0) return 0;
        if (dp[index] != -1) return dp[index];

        int pick = nums[index] + helper(nums, index - 2, dp);
        int notPick = helper(nums, index - 1, dp);

        return dp[index] = Math.max(pick, notPick);
    }

    public static int robOpt(int[] nums) {

        int past = 0, prev = 0;
        for (int num : nums) {

            int curr = Math.max(prev, num + past);
            past = prev;
            prev = curr;
        }

        return prev;
    }

    // LeetCode: 55. Jump Game
    public static boolean canJump(int[] nums) {

        int far = 0;
        for (int i = 0; i < nums.length; i++) {

            if (i > far) return false;
            far = Math.max(far, i + nums[i]);
        }

        return true;
    }

    // LeetCode: 1277. Count Square Submatrices with All Ones
    public static int countSquares(int[][] matrix) {

        int rowLen = matrix.length, colLen = matrix[0].length;
        int[][] dp = new int[rowLen][colLen];

        for (int row = 0; row < rowLen; row++) {

            dp[row][0] =  matrix[row][0];
        }

        for (int col = 0; col < colLen; col++) {

            dp[0][col] =  matrix[0][col];
        }

        for (int row = 1; row < rowLen; row++) {

            for (int col = 1; col < colLen; col++) {

                if (matrix[row][col] == 1) {

                    // up, left, digonal left
                    dp[row][col] = 1 + Math.min(dp[row - 1][col], Math.min(dp[row][col - 1], dp[row - 1][col - 1]));
                }
            }
        }

        int total = 0;
        for (int[] row : dp) {

            for (int col : row) {

                total += col;
            }
        }

        return total;
    }

    // LeetCode: 221. Maximal Square
    public static int maximalSquare(char[][] matrix) {

        int rowLen = matrix.length, colLen = matrix[0].length;
        int[][] dp = new int[rowLen][colLen];

        for (int row = 0; row < rowLen; row++) {

            dp[row][0] = matrix[row][0] - '0';
        }

        for (int col = 0; col < colLen; col++) {

            dp[0][col] = matrix[0][col] - '0';
        }

//        System.out.println("dp = " + Arrays.deepToString(dp));

        for (int row = 1; row < rowLen; row++) {

            for (int col = 1; col < colLen; col++) {

                if (matrix[row][col] == '1') {

                    dp[row][col] = 1 + Math.min(dp[row - 1][col], Math.min(dp[row][col - 1], dp[row - 1][col - 1]));
                }
            }
        }

        int max = 0;
        for (int[] row : dp) {

            for (int col : row) {

                max = Math.max(max, col);
            }
        }

        // area
        return max * max;
    }

    // LeetCode: 322. Coin Change
    public static int coinChange(int[] coins, int amount) {

        if (amount < 1) return 0;

        int[] minCoinDp = new int[amount + 1];

        for (int i = 1; i <= amount; i++) {

            minCoinDp[i] = Integer.MAX_VALUE;

            // Try Each Coins
            for (int coin : coins) {

                if (coin <= i && minCoinDp[i - coin] != Integer.MAX_VALUE) {

                    minCoinDp[i] = Math.min(minCoinDp[i], minCoinDp[i - coin] + 1);
                }
            }
        }

        return minCoinDp[amount] ==  Integer.MAX_VALUE ? -1 : minCoinDp[amount];
    }

    // GFG: Subset Sum Problem
    static boolean isSubsetSum(int arr[], int sum) {

        Boolean[][] memo = new Boolean[arr.length + 1][sum + 1];
        return helper(arr, arr.length - 1, sum, memo);
    }

    private static boolean helper(int[] arr, int index, int target, Boolean[][] memo) {

        if (target == 0) return true;
        if (index == 0) return arr[0] == target;

        if (memo[index][target] != null) return memo[index][target];

        boolean notPick = helper(arr, index - 1, target, memo);
        boolean pick = false;
        if (arr[index] <= target) {

            pick = helper(arr, index - 1, target - arr[index], memo);
        }

        return memo[index][target] = notPick || pick;
    }

    // LeetCode: 416. Partition Equal Subset Sum
    public static boolean canPartition(int[] nums) {

        int total = 0;
        for (int num : nums) total += num;

        if (total % 2 != 0) return false;
        int target = total / 2;
        int n = nums.length;
        Boolean[][] memo = new Boolean[n + 1][target + 1];

        return helper(nums, n - 1, target, memo);
    }

    // LeetCode: 300. Longest Increasing Subsequence
    public static int lengthOfLIS(int[] nums) {

        Integer[][] memo = new Integer[nums.length][nums.length];
        return helper(0, -1, nums, memo);
    }

    private static int helper(int index, int prevIndex, int[] nums, Integer[][] memo) {

        if (index == nums.length) return 0;

        if (memo[index][prevIndex + 1] != null) return memo[index][prevIndex + 1];

        // not take current
        int notTake = helper(index + 1, prevIndex, nums, memo);

        // take current if increasing
        int take = 0;
        if (prevIndex == -1 || nums[index] > nums[prevIndex]) {

            take = 1 + helper(index + 1, index, nums, memo);
        }

        return memo[index][prevIndex + 1] = Math.max(take, notTake);
    }

    public static void main(String[] args) {

        int fibNormal = fibNormal(8);
        System.out.println("fibNormal = " + fibNormal);

        int fibMemo = fibMemo(8);
        System.out.println("fibMemo = " + fibMemo);

        int fibTab = fibTab(8);
        System.out.println("fibTab = " + fibTab);

        int fibOpt = fibOpt(8);
        System.out.println("fibOpt = " + fibOpt);

        int numDecodings = numDecodings("226");
        System.out.println("numDecodings = " + numDecodings);

        int maxProduct = maxProduct(new int[]{2, 3, -2, 4});
        System.out.println("maxProduct = " + maxProduct);

        int rob = rob(new int[]{2, 7, 9, 3, 1});
        System.out.println("rob = " + rob);

        int robOpt = robOpt(new int[]{2, 7, 9, 3, 1});
        System.out.println("robOpt = " + robOpt);

        boolean canJump = canJump(new int[]{2, 3, 1, 1, 4});
        System.out.println("canJump = " + canJump);

        int[][] matrix = {
                {0, 1, 1, 1},
                {1, 1, 1, 1},
                {0, 1, 1, 1}
        };
        int countSquares = countSquares(matrix);
        System.out.println("countSquares = " + countSquares);

        char[][] square = {
                {'1', '0', '1', '0', '0'},
                {'1', '0', '1', '1', '1'},
                {'1', '1', '1', '1', '1'},
                {'1', '0', '0', '1', '0'}
        };
        int maximalSquare = maximalSquare(square);
        System.out.println("maximalSquare = " + maximalSquare);

        int coinChange = coinChange(new int[]{1, 2, 3, 4, 5}, 6);
        System.out.println("coinChange = " + coinChange);

        boolean subsetSum = isSubsetSum(new int[]{3, 34, 4, 12, 5, 2}, 9);
        System.out.println("subsetSum = " + subsetSum);

        boolean canPartition = canPartition(new int[]{1, 5, 11, 5});
        System.out.println("canPartition = " + canPartition);

        int lengthOfLIS = lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18});
        System.out.println("lengthOfLIS = " + lengthOfLIS);
    }
}
