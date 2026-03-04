package greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GreedyProblems {

    // LeetCode: 134. Gas Station
    public static int canCompleteCircuit(int[] gas, int[] cost) {

        int gasSum = 0, costSum = 0;
        for (int i = 0; i < gas.length; i++) {

            gasSum += gas[i];
            costSum += cost[i];
        }

        if (gasSum < costSum) {

            return -1;
        }

        int totalGas = 0, startingPoint = 0;
        for (int i = 0; i < gas.length; i++) {

            totalGas += gas[i] - cost[i];
            if (totalGas < 0) {

                totalGas = 0;
                startingPoint = i + 1;
            }
        }

        return startingPoint;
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

    // LeetCode: 56. Merge Intervals
    public static int[][] merge(int[][] intervals) {

        List<int[]> list = new ArrayList<>();
        if (intervals == null || intervals.length == 0) return new int[0][0];

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0])); // asc order

        int start = intervals[0][0], end = intervals[0][1];
        for (int[] current : intervals) {

            if (current[0] <= end) {

                end = Math.max(end, current[1]);
            } else {

                list.add(new int[]{start, end});
                start = current[0];
                end = current[1];
            }
        }
        list.add(new int[]{start, end});

        return list.toArray(int[][]::new);
    }

    // GFG: Meeting Rooms
    public static boolean canAttend(int[][] arr) {

        if (arr == null || arr.length == 0) return true;

        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0])); // asc order

        for (int i = 1; i < arr.length; i++) {

            // cur start < prev end
            if (arr[i][0] < arr[i - 1][1]) return false;
        }

        return true;
    }

    public static void main(String[] args) {

        int canCompleteCircuit = canCompleteCircuit(new int[]{1, 2, 3, 4, 5}, new int[]{3, 4, 5, 1, 2});
        System.out.println("canCompleteCircuit = " + canCompleteCircuit);

        String largestNumber = largestNumber(new int[]{3, 30, 34, 5, 9});
        System.out.println("largestNumber = " + largestNumber);

        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int[][] merge = merge(intervals);
        System.out.println("merge = " + Arrays.deepToString(merge));

        int[][] meetings = {{1, 4}, {10, 15}, {7, 10}, {17, 18}};
        boolean canAttend = canAttend(meetings);
        System.out.println("canAttend = " + canAttend);

    }
}
