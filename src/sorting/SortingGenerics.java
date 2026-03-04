package sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortingGenerics {

    public static void compareDemo() {

        // Understanding how java compares will work
        System.out.println("Integer.compare(2, 1) = " + Integer.compare(2, 1)); // 1
        System.out.println("Integer.compare(2, 2) = " + Integer.compare(2, 2)); // 0
        System.out.println("Integer.compare(2, 3) = " + Integer.compare(2, 3)); // -1
    }


    public static void compareToCall(List<Integer> list) {

        Collections.sort(list, (o1, o2) -> {

            System.out.println("o1 = " + o1);
            System.out.println("o2 = " + o2);

            System.out.println("o1.compareTo(o2) = " + o1.compareTo(o2));

            return o1.compareTo(o2);
        });

        System.out.println("list = " + list);
    }

    // O(n2) - time, O(1) - space
    public static <T extends Comparable<? super T>> List<T> bubbleSort(List<T> list) {

        int size = list.size();
        for (int i = 0; i < size; i++) {

            // if below loop not swapped at one time also then it means already sorted.
            boolean isSwapped = false;
            for (int j = 0; j < size - 1; j++) {

                // Compare current with next element.
                if (list.get(j).compareTo(list.get((j + 1))) > 0) {

                    // swap
                    T temp = list.get(j);
                    list.set(j, list.get((j + 1)));
                    list.set((j + 1), temp);
                    isSwapped = true;
                }
            }

            if (!isSwapped) {

                return list;
            }
        }

        return list;
    }

    // O(n2) - time, O(1) - space
    public static <T extends Comparable<? super T>> List<T> selectionSort(List<T> list) {

        int size = list.size();
        for (int i = 0; i < size - 1; i++) {

            // find the smallest element and swap with first element.
            int smallestIndex = i;
            for (int j = (i + 1); j < size; j++) {

                if (list.get(smallestIndex).compareTo(list.get(j)) > 0) {

                    smallestIndex = j;
                }
            }

            // swap
            T temp = list.get(i);
            list.set(i, list.get(smallestIndex));
            list.set(smallestIndex, temp);
        }

        return list;
    }

    // O(n) - time, O(1) - space
    public static <T extends Comparable<? super T>> List<T> insertionSort(List<T> list) {

        int size = list.size();
        for (int i = 0; i < size; i++) {

            T current = list.get(i);
            int j = i - 1; // checking backward

            // note here comparing current with previous values
            while (j >= 0 && current.compareTo(list.get(j)) < 0) {

                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, current);
        }

        return list;
    }

    // O(n log n) - time, O(n) - space
    public static <T extends Comparable<? super T>> List<T> mergeSort(List<T> list) {

        int size = list.size();
        splitArray(list, 0, (size - 1));
        return list;
    }

    private static <T extends Comparable<? super T>> void splitArray(List<T> list, int left, int right) {

        if (left < right) {

            int mid = left + (right - left) / 2;
            splitArray(list, left, mid);
            splitArray(list, (mid + 1), right);
            mergeArray(list, left, mid, right);
        }
    }

    private static <T extends Comparable<? super T>> void mergeArray(List<T> list, int left, int mid, int right) {

        int leftSize = (mid - left) + 1;
        int rightSize = right - mid;

        List<T> leftArray = new ArrayList<>(leftSize);
        List<T> rightArray = new ArrayList<>(rightSize);

        for (int i = 0; i < leftSize; i++) {

            leftArray.add(list.get((left + i)));
        }

        for (int j = 0; j < rightSize; j++) {

            rightArray.add(list.get((mid + 1 + j)));
        }

        int i = 0, j = 0, counter = left; // starting at left
        while (i < leftSize && j < rightSize) {

            if (leftArray.get(i).compareTo(rightArray.get(j)) < 0) {

                list.set(counter++, leftArray.get(i++));
            } else {

                list.set(counter++, rightArray.get(j++));
            }
        }

        while (i < leftSize) {

            list.set(counter++, leftArray.get(i++));
        }

        while (j < rightSize) {

            list.set(counter++, rightArray.get(j++));
        }
    }

    public static void main(String[] args) {

        compareDemo();

        compareToCall(new ArrayList<>(List.of(1, 2, 3, 5, 4)));

        List<Integer> list = new ArrayList<>(List.of(2, 4, 1, 6, 8, 5, 8, 9, 7, 10, 3));
        List<Integer> bubbleSort = bubbleSort(list);
        System.out.println("bubbleSort = " + bubbleSort);

        list = new ArrayList<>(List.of(2, 4, 1, 6, 8, 5, 8, 9, 7, 10, 3));
        List<Integer> selectionSort = selectionSort(list);
        System.out.println("selectionSort = " + selectionSort);

        list = new ArrayList<>(List.of(2, 4, 1, 6, 8, 5, 8, 9, 7, 10, 3));
        List<Integer> insertionSort = insertionSort(list);
        System.out.println("insertionSort = " + insertionSort);

        list = new ArrayList<>(List.of(2, 4, 1, 6, 8, 5, 8, 9, 7, 10, 3));
        List<Integer> mergeSort = mergeSort(list);
        System.out.println("mergeSort = " + mergeSort);
    }
}
