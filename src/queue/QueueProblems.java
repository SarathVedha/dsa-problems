package queue;

import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

public class QueueProblems {

    // LeetCode: 239. Sliding Window Maximum
    public static int[] maxSlidingWindow(int[] nums, int k) {

        if (nums == null || nums.length == 0) return new int[0];

        int length = nums.length;
        int[] ans = new int[length - k + 1];
        Deque<Integer> deque = new LinkedList<>();

        for (int i = 0; i < length; i++) {

            // Not in range remove first
            if (!deque.isEmpty() && deque.peekFirst() <= i - k) {

                deque.pollFirst();
            }

            // remove small values and add max in it
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {

                deque.pollLast();
            }

            deque.offerLast(i);

            // populating from the kth
            if (i >= k - 1) {

                if (!deque.isEmpty()) {

                    ans[i - k + 1] = nums[deque.peekFirst()];
                }
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] maxSlidingWindow = maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3);
        System.out.println("maxSlidingWindow = " + Arrays.toString(maxSlidingWindow));
    }
}
