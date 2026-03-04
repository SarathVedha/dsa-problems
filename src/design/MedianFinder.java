package design;

import java.util.Comparator;
import java.util.PriorityQueue;

public class MedianFinder {

    // LeetCode: 295. Find Median from Data Stream

    private final PriorityQueue<Integer> minHeap;
    private final PriorityQueue<Integer> maxHeap;
    private boolean even = true;

    public MedianFinder() {

        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
    }

    public void addNum(int num) {

        if (even) {

            minHeap.offer(num);
            maxHeap.offer(minHeap.poll());
        } else {

            maxHeap.offer(num);
            minHeap.offer(maxHeap.poll());
        }

        even = !even;
    }

    public double findMedian() {

        if (even) {

            if (maxHeap.isEmpty() || minHeap.isEmpty()) return 0;

            return (double) (maxHeap.peek() + minHeap.peek()) / 2;
        } else {

            if (maxHeap.isEmpty()) return 0;

            return maxHeap.peek();
        }
    }

    public static void main(String[] args) {

        MedianFinder medianFinder = new MedianFinder();
        medianFinder.addNum(1);    // arr = [1]
        medianFinder.addNum(2);    // arr = [1, 2]
        double median = medianFinder.findMedian();// return 1.5 (i.e., (1 + 2) / 2)
        System.out.println("median = " + median);
        medianFinder.addNum(3);    // arr[1, 2, 3]
        double median1 = medianFinder.findMedian();// return 2.0
        System.out.println("median1 = " + median1);
    }
}
