package priorityqueue;

import java.util.*;

public class PriorityQueueProblems {

    // LeetCode: 973. K Closest Points to Origin
    public static int[][] kClosest(int[][] points, int k) {

        Queue<kClosestPoints> priorityQueue = new PriorityQueue<>();

        for (int[] point : points) {

            // calculate formula sqrt of point (x1 - x2)* + (y1 - y2)*
            // simplifies from x1 and y1 is always (0, 0) so, sqrt of (x2)* + (y2)*
            double sqrt = Math.sqrt((-point[0] * -point[0]) + (-point[1] * -point[1]));
            priorityQueue.offer(new kClosestPoints(sqrt, point[0], point[1]));
        }

        int index = 0;
        int[][] ans = new int[k][2];
        //(k-- > 0) -> k-- will reduce after using the value k  and > greater than 0
        while (k-- > 0 && !priorityQueue.isEmpty()) {

            kClosestPoints poll = priorityQueue.poll();
            ans[index][0] = poll.x;
            ans[index][1] = poll.y;
            index++;
        }

        return ans;
    }

    public static class kClosestPoints implements Comparable<kClosestPoints> {

        double val;
        int x, y;

        public kClosestPoints(double val, int x, int y) {
            this.val = val;
            this.x = x;
            this.y = y;
        }

        @Override
        public int compareTo(kClosestPoints o) {

//            if (this.val > o.val) {
//
//                return 1;
//            } else if (this.val < o.val) {
//
//                return -1;
//            } else {
//
//                return 0;
//            }

            return Double.compare(this.val, o.val);
        }
    }

    // LeetCode: 215. Kth Largest Element in an Array
    public static int findKthLargest(int[] nums, int k) {

        Queue<Integer> priorityQueue = new PriorityQueue<>();

        for (int num : nums) {

            priorityQueue.offer(num);
            if (priorityQueue.size() > k) {

                priorityQueue.poll();
            }
        }

        return priorityQueue.isEmpty() ? 0 : priorityQueue.peek();
    }

    // LeetCode: 692. Top K Frequent Words
    public static List<String> topKFrequent(String[] words, int k) {

        Map<String, Integer> freq = new HashMap<>();

        for (String word : words) {

            freq.compute(word, (key, value) -> value == null ? 1 : ++value);
        }

        System.out.println("freq = " + freq);

        Queue<Map.Entry<String, Integer>> entryPriorityQueue = new PriorityQueue<>((o1, o2) -> {

            if (o1.getValue().equals(o2.getValue())) { // if freq is same then compare string lexicographic

                return o2.getKey().compareTo(o1.getKey());
            } else {

                return o1.getValue().compareTo(o2.getValue());
            }
        });

        for (Map.Entry<String, Integer> entry : freq.entrySet()) {

            entryPriorityQueue.offer(entry);
            if (entryPriorityQueue.size() > k) {

                entryPriorityQueue.poll();
            }
        }

        List<String> ans = new ArrayList<>(k);
        while (!entryPriorityQueue.isEmpty()) {

            ans.addFirst(entryPriorityQueue.poll().getKey());
        }

        return ans;
    }

    // LeetCode: 658. Find K Closest Elements
    public static List<Integer> findClosestElements(int[] arr, int k, int x) {

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>((o1, o2) -> {

            if (Math.abs((o2 - x)) == Math.abs(o1 - x)) {

                return o2.compareTo(o1); // largest element first
            } else {

                return Math.abs(o2 - x) - Math.abs(o1 - x);
            }
        });

        for (int i : arr) {

            priorityQueue.offer(i);
            if (priorityQueue.size() > k) {

                priorityQueue.poll();
            }
        }

        List<Integer> ans = new ArrayList<>(priorityQueue);
        ans.sort(Integer::compareTo);

        return ans;
    }

    // LeetCode: 621. Task Scheduler
    public static int leastInterval(char[] tasks, int n) {

        // freq of tasks
        Map<Character, Integer> tasksFreq = new HashMap<>();
        for (char task : tasks) {

            tasksFreq.compute(task, (kay, value) -> value != null ? ++value : 1);
        }
        System.out.println("tasksFreq = " + tasksFreq);

        // MaxHeap getting most freq tasks to execute
        Queue<Integer> maxHeapQueue = new PriorityQueue<>(Comparator.reverseOrder());
        maxHeapQueue.addAll(tasksFreq.values());
        System.out.println("maxHeapQueue = " + maxHeapQueue);

        // to store cooldown period
        Queue<int[]> cooldown = new LinkedList<>();
        int time = 0;

        while (!maxHeapQueue.isEmpty() || !cooldown.isEmpty()) {

            // Task time calculated here
            time++;

            // Check if any task has reached cooldown time (Means we can use it again)
            // new int[]{nextAvailableTime, remainingFreq}
            if (!cooldown.isEmpty() && cooldown.peek()[0] == time) {

                maxHeapQueue.add(cooldown.poll()[1]);
            }

            if (!maxHeapQueue.isEmpty()) {

                Integer freq = maxHeapQueue.poll();
                // the current freq time already calculated in above so minus.
                int remainingFreq = freq - 1;
                if (remainingFreq > 0) {

                    // remaining freq need to do after the number n tag for adding with current time.
                    int nextAvailableTime = time + n + 1;
                    cooldown.offer(new int[]{nextAvailableTime, remainingFreq});
                }
            }

        }

        return time;
    }

    public static void main(String[] args) {

        int[][] kClosest = kClosest(new int[][]{{3, 3}, {5, -1}, {-2, 4}}, 2);
        System.out.println("kClosest = " + Arrays.deepToString(kClosest));

        int kthLargest = findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4);
        System.out.println("kthLargest = " + kthLargest);

        List<String> topKFrequent = topKFrequent(new String[]{"the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"}, 4);
        System.out.println("topKFrequent = " + topKFrequent);

        List<Integer> closestElements = findClosestElements(new int[]{1, 1, 2, 3, 4, 5}, 4, -1);
        System.out.println("closestElements = " + closestElements);

        int leastInterval = leastInterval(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 2);
        System.out.println("leastInterval = " + leastInterval);
    }
}
