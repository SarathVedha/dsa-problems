package binarysearch;

public class BinarySearchProblems {

    // LeetCode: 704. Binary Search
    public static int search(int[] nums, int target) {

        int start = 0, end = nums.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {

                return mid;
            } else if (nums[mid] < target) {

                start = mid + 1;
            } else {

                end = mid - 1;
            }
        }

        return -1;
    }

    // LeetCode: 33. Search in Rotated Sorted Array
    public static int searchRotated(int[] nums, int target) {

        int start = 0, end = nums.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {

                return mid;
            }

            // left-side
            if (nums[start] <= nums[mid]) {

                if (nums[start] <= target && nums[mid] >= target) {

                    end = mid - 1;
                } else {

                    start = mid + 1;
                }
            } else {

                // right-side
                if (nums[mid] <= target && nums[end] >= target) {

                    start = mid + 1;
                } else {

                    end = mid - 1;
                }
            }
        }

        return -1;
    }

    // LeetCode: 74. Search a 2D Matrix
    public static boolean searchMatrix(int[][] matrix, int target) {

        for (int[] row : matrix) {

            if (row[0] <= target && row[row.length - 1] > target) {

                return search(row, target) != -1;
            }
        }

        return false;
    }

    public static boolean searchMatrixOptimized(int[][] matrix, int target) {

        int m = matrix.length;
        int n = matrix[0].length;
        int start = 0, end = (m * n) - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            int rowIndex = mid / m;
            int colIndex = mid % m;

            if (matrix[rowIndex][colIndex] == target) {

                return true;
            } else if (matrix[rowIndex][colIndex] < target) {

                start = mid + 1;
            } else {

                end = mid - 1;
            }
        }

        return false;
    }

    // LeetCode: 153. Find Minimum in Rotated Sorted Array
    public static int findMin(int[] nums) {

        int start = 0, end = nums.length - 1;

        while (start < end) {

            int mid = start + (end - start) / 2;

            if (nums[mid] < nums[end]) {

                end = mid;
            } else {

                start = mid + 1;
            }
        }

        return nums[start];
    }

    // LeetCode: 378. Kth Smallest Element in a Sorted Matrix
    public static int kthSmallest(int[][] matrix, int k) {

        int start = matrix[0][0], end = matrix[matrix.length - 1][matrix[0].length - 1];
        int ans = -1;
        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (counter(matrix, mid) >= k) {
                ans = mid;
                end = mid - 1;
            } else {

                start = mid + 1;
            }
        }

        return ans;
    }

    public static int counter(int[][] matrix, int mid) {

        int colLength = matrix[0].length - 1;
        int counter = 0;

        for (int[] row : matrix) {

            while (colLength >= 0 && row[colLength] > mid) {

                colLength--;
            }

            counter += (colLength + 1);
        }

        return counter;
    }

    public static void main(String[] args) {

        int search = search(new int[]{-1, 0, 3, 5, 9, 12}, 9);
        System.out.println("search = " + search);

        int searchRotated = searchRotated(new int[]{4, 5, 6, 7, 0, 1, 2}, 0);
        System.out.println("searchRotated = " + searchRotated);

        int[][] matrix = {
                {1, 3, 5, 7},
                {10, 11, 16, 20},
                {23, 30, 34, 60}
        };
        boolean searchMatrix = searchMatrix(matrix, 3);
        System.out.println("searchMatrix = " + searchMatrix);

        boolean searchMatrixOptimized = searchMatrixOptimized(matrix, 3);
        System.out.println("searchMatrixOptimized = " + searchMatrixOptimized);

        int findMin = findMin(new int[]{4, 5, 6, 7, 0, 1, 2});
        System.out.println("findMin = " + findMin);

        int[][] matrixs = {
                {1, 5, 9},
                {10, 11, 13},
                {12, 13, 15}
        };

        int kthSmallest = kthSmallest(matrixs, 8);
        System.out.println("kthSmallest = " + kthSmallest);
    }

    // LeetCode: 162. Find Peak Element
    public int findPeakElement(int[] nums) {

        int start = 0, end = nums.length - 1;

        while (start < end) {

            int mid = start + (end - start) / 2;

            if (nums[mid] > nums[mid + 1]) {

                end = mid;
            } else {

                start = mid + 1;
            }
        }

        return start;
    }

    // LeetCode: 69. Sqrt(x)
    public int mySqrt(int x) {

        int start = 1, end = x - 1;
        int result = 1;

        while (start < end) {

            int mid = start + (end - start) / 2;

            if (mid > x / mid) {

                end = mid;
            } else {

                result = mid;
                start = mid + 1;
            }
        }

        return result;
    }
}
