package binarysearch;

import java.util.ArrayList;
import java.util.List;

public class BinarySearchGenerics {

    public static void compareDemo() {

        // Understanding how java compares work
        System.out.println("Integer.compare(2, 1) = " + Integer.compare(2, 1)); // 1
        System.out.println("Integer.compare(2, 2) = " + Integer.compare(2, 2)); // 0
        System.out.println("Integer.compare(2, 3) = " + Integer.compare(2, 3)); // -1
    }

    public static <T extends Comparable<? super T>> boolean binarySearch(List<T> list, T target) {

        int start = 0, end = list.size() - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (list.get(mid).compareTo(target) == 0) {

                return true;
            } else if (list.get(mid).compareTo(target) > 0) {

                end = mid - 1;
            } else {

                start = mid + 1;
            }
        }

        return false;
    }

    public static <T extends Comparable<? super T>> boolean binarySearchRecursion(List<T> list, T target) {

        return helper(list, target, 0, list.size() - 1);
    }

    private static <T extends Comparable<? super T>> boolean helper(List<T> list, T target, int start, int end) {

        // Base Condition
        if (start > end) {

            return false;
        }

        int mid = start + (end - start) / 2;
        if (list.get(mid).compareTo(target) == 0) {

            return true;
        } else if (list.get(mid).compareTo(target) > 0) {

            return helper(list, target, start, (mid - 1));
        } else {

            return helper(list, target, (mid + 1), end);
        }
    }


    public static void main(String[] args) {

        compareDemo();

        boolean binarySearch = binarySearch(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9)), 5);
        System.out.println("binarySearch = " + binarySearch);

        boolean binarySearchRecursion = binarySearchRecursion(new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9)), 1);
        System.out.println("binarySearchRecursion = " + binarySearchRecursion);
    }
}
