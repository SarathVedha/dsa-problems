package matrix;

import java.util.*;

public class MatrixProblems {

    //    Matrix:
//    1. Squared Matrix n*n = 2*2
//    2. Rectangular Matrix n*m = 2*3
    public static void squaredMatrix() {

        int[][] squaredMatrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("squaredMatrix: " + Arrays.deepToString(squaredMatrix));
    }

    public static void rectangularMatrix() {

        int[][] rectangularMatrix = {
                {-1, 1, 2, 3},
                {4, 5, 6},
                {7, 8, 9, 10}
        };

        System.out.println("rectangularMatrix: " + Arrays.deepToString(rectangularMatrix));
    }

    //    Matrix Traversal
//    1. Row-Wise Traversal
//    2. Column-Wise Traversal
//    3. Diagonal Traversal
    public static void rowWiseTraversal() {

        int[][] squaredMatrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("rowWiseTraversal Normal For Loop");
        for (int row = 0; row < squaredMatrix.length; row++) {

            for (int col = 0; col < squaredMatrix[row].length; col++) {

                System.out.print(squaredMatrix[row][col] + " ");
            }
            System.out.println();
        }

        System.out.println("rowWiseTraversal ForEach Loop");
        for (int[] matrix : squaredMatrix) {

            for (int i : matrix) {

                System.out.print(i + " ");
            }
            System.out.println();
        }
    }

    public static void colWiseTraversal() {

        int[][] squaredMatrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("colWiseTraversal Normal For Loop");
        for (int row = 0; row < squaredMatrix.length; row++) {

            for (int col = 0; col < squaredMatrix[row].length; col++) {

                System.out.print(squaredMatrix[col][row] + " ");
            }
            System.out.println();
        }
    }

    public static void diagonalLeftToRightTraversal() {

        int[][] squaredMatrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("diagonalLeftToRightTraversal Double For Loop");
        for (int row = 0; row < squaredMatrix.length; row++) {

            for (int col = 0; col < squaredMatrix[row].length; col++) {

                if (row == col) { // note
                    System.out.println(squaredMatrix[row][col]);
                }
            }
        }

        System.out.println("diagonalLeftToRightTraversal Single For Loop");
        for (int i = 0; i < squaredMatrix.length; i++) {

            System.out.println(squaredMatrix[i][i]);
        }
    }

    public static void diagonalRightToLeftTraversal() {

        int[][] squaredMatrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        System.out.println("diagonalLeftToRightTraversal Double For Loop");
        for (int row = 0; row < squaredMatrix.length; row++) {

            for (int col = 0; col < squaredMatrix[row].length; col++) {

                if ((row + col) == (squaredMatrix.length - 1)) { // note

                    System.out.println(squaredMatrix[row][col]);
                }
            }
        }

        System.out.println("diagonalLeftToRightTraversal Single For Loop");
        for (int i = 0; i < squaredMatrix.length; i++) {

            System.out.println(squaredMatrix[i][((squaredMatrix.length - 1) - i)]); // note
        }
    }

    // LeetCode: 48. Rotate Image
    public static int[][] rotate(int[][] matrix) {

        // diagonal transpose
        for (int row = 0; row < matrix.length; row++) {

            for (int col = 0; col < row; col++) {

                // swap
                int temp = matrix[row][col];
                matrix[row][col] = matrix[col][row];
                matrix[col][row] = temp;
            }
        }
        System.out.println("matrix diagonal transpose = " + Arrays.deepToString(matrix));

        //reverse row
        for (int[] row : matrix) {

            int start = 0;
            int end = row.length - 1;

            while (start < end) {

                //swap
                int temp = row[start];
                row[start] = row[end];
                row[end] = temp;
                start++;
                end--;
            }
        }

        return matrix;
    }

    // LeetCode: 54. Spiral Matrix
    public static List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> list = new ArrayList<>();
        int row = matrix.length, col = matrix[0].length;
        int left = 0, right = col - 1, top = 0, bottom = row - 1;
        int direction = 0;

        while (left <= right && top <= bottom) {

            switch (direction) {

                case 0 -> {

                    // left to right
                    for (int i = left; i <= right; i++) {
                        list.add(matrix[top][i]);
                    }
                    top++;
                }
                case 1 -> {

                    // top to bottom
                    for (int i = top; i <= bottom; i++) {
                        list.add(matrix[i][right]);
                    }
                    right--;
                }
                case 2 -> {

                    // right to left
                    for (int i = right; i >= left; i--) {
                        list.add(matrix[bottom][i]);
                    }
                    bottom--;
                }
                case 3 -> {

                    // bottom to top
                    for (int i = bottom; i >= top; i--) {
                        list.add(matrix[i][left]);
                    }
                    left++;
                }
            }

            direction = (direction + 1) % 4;
        }

        return list;
    }

    // LeetCode: 36. Valid Sudoku
    public static boolean isValidSudoku(char[][] board) {

        Map<String, Integer> map = new HashMap<>();

        for (int row = 0; row < board.length; row++) {

            for (int col = 0; col < board[row].length; col++) {

                if ('.' != board[row][col]) {

                    String rows = board[row][col] + "row" + row;
                    String cols = board[row][col] + "col" + col;
                    String box = board[row][col] + "box" + (row / 3) + "and" + (col / 3); // box is 3*3

                    map.compute(rows, (key, value) -> value != null ? ++value : 1);
                    map.compute(cols, (key, value) -> value != null ? ++value : 1);
                    map.compute(box, (key, value) -> value != null ? ++value : 1);

                    if (map.get(rows) > 1 || map.get(cols) > 1 || map.get(box) > 1) {

                        return false;
                    }
                }
            }
        }

        return true;
    }

    // LeetCode: 2133. Check if Every Row and Column Contains All Numbers
    public static boolean checkValid(int[][] matrix) {

        Map<String, Integer> map = new HashMap<>();

        for (int row = 0; row < matrix.length; row++) {

            for (int col = 0; col < matrix[row].length; col++) {

                String rows = matrix[row][col] + "row" + row;
                String cols = matrix[row][col] + "col" + col;

                map.compute(rows, (key, value) -> value != null ? ++value : 1);
                map.compute(cols, (key, value) -> value != null ? ++value : 1);

                if (map.get(rows) > 1 || map.get(cols) > 1) {

                    return false;
                }
            }
        }

        return true;
    }

    public static boolean checkValidOptimized(int[][] matrix) {

        for (int row = 0; row < matrix.length; row++) {

            Set<Integer> rows = new HashSet<>();
            Set<Integer> cols = new HashSet<>();
            for (int col = 0; col < matrix[row].length; col++) {

                if (!rows.add(matrix[row][col]) || !cols.add(matrix[col][row])) {

                    return false;
                }
            }
        }

        return true;
    }

    // LeetCode: 2529. Maximum Count of Positive Integer and Negative Integer
    public static int maximumCount(int[] nums) {

        int negativeCount = binarySearch(nums, 0);
        int positiveCount = nums.length - binarySearch(nums, 1);

        return Math.max(negativeCount, positiveCount);
    }

    private static int binarySearch(int[] num, int target) {

        int start = 0, end = num.length - 1, result = num.length;

        while (start <= end) {

            int mid = (start + end) >> 1;

            if (num[mid] < target) {

                start = mid + 1;
            } else {

                result = mid;
                end = mid - 1;
            }
        }

        return result;
    }

    // LeetCode: 73. Set Matrix Zeroes
    public static void setZeroes(int[][] matrix) {

        int rowLength = matrix.length, colLength = matrix[0].length;
        Set<Integer> rows = new HashSet<>();
        Set<Integer> cols = new HashSet<>();

        for (int row = 0; row < matrix.length; row++) {

            for (int col = 0; col < matrix[row].length; col++) {

                if (matrix[row][col] == 0) {

                    rows.add(row); // mark zero row
                    cols.add(col); // mark zero col
                }
            }
        }

        // make rows with zeros
        for (Integer row : rows) {

            for (int col = 0; col < colLength; col++) {

                matrix[row][col] = 0;
            }
        }

        // make cols with zeros
        for (Integer col : cols) {

            for (int row = 0; row < rowLength; row++) {

                matrix[row][col] = 0;
            }
        }
    }

    // LeetCode: 840. Magic Squares In Grid
    public static int numMagicSquaresInside(int[][] grid) {

        int rowLength = grid.length, colLength = grid[0].length;
        int result = 0;

        for (int rows = 0; rows < rowLength - 2; rows++) {

            for (int cols = 0; cols < colLength - 2; cols++) {

                if (isMagicSquare(grid, rows, cols)) {

                    result++;
                }
            }
        }

        return result;
    }

    private static boolean isMagicSquare(int[][] grid, int rows, int cols) {

        Set<Integer> set = new HashSet<>();
        int sum = 15;

        // Check 1 - 9 and already present
        for (int row = 0; row < 3; row++) {

            for (int col = 0; col < 3; col++) {

                int num = grid[rows + row][cols + col];
                if (num < 1 || num > 9 || set.contains(num)) {

                    return false;
                }
                set.add(num);
            }
        }

        // row and col sum
        for (int i = 0; i < 3; i++) {

            int row = rows + i;
            if ((grid[row][cols] + grid[row][cols + 1] + grid[row][cols + 2]) != sum) {

                return false;
            }

            int col = cols + i;
            if ((grid[rows][col] + grid[rows + 1][col] + grid[rows + 2][col]) != sum) {

                return false;
            }
        }

        // diagonal sum
        if (grid[rows][cols] + grid[rows + 1][cols + 1] + grid[rows + 2][cols + 2] != sum) {

            return false;
        }

        return grid[rows][cols + 2] + grid[rows + 1][cols + 1] + grid[rows + 2][cols] == sum;
    }

    public static void main(String[] args) {

        squaredMatrix();
        rectangularMatrix();
        rowWiseTraversal();
        colWiseTraversal();
        diagonalLeftToRightTraversal();
        diagonalRightToLeftTraversal();

        int[][] image = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int[][] rotate = rotate(image);
        System.out.println("rotate = " + Arrays.deepToString(rotate));

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        List<Integer> spiralOrder = spiralOrder(matrix);
        System.out.println("spiralOrder = " + spiralOrder);

        char[][] board = {
                {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
                {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
                {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
                {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
                {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
                {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
                {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        boolean validSudoku = isValidSudoku(board);
        System.out.println("validSudoku = " + validSudoku);

        int[][] matrixCheck = {
                {1, 2, 3},
                {3, 1, 2},
                {2, 3, 1}
        };
        boolean checkValid = checkValidOptimized(matrixCheck);
        System.out.println("checkValid = " + checkValid);

        int maximumCount = maximumCount(new int[]{5, 20, 66, 1314});
        System.out.println("maximumCount = " + maximumCount);

        int[][] zeroMatrix = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };
        setZeroes(zeroMatrix);
        System.out.println("zeroMatrix = " + Arrays.deepToString(zeroMatrix));

        int[][] magicMatrix = {
                {4, 3, 8, 4},
                {9, 5, 1, 9},
                {2, 7, 6, 2}
        };
        int numMagicSquaresInside = numMagicSquaresInside(magicMatrix);
        System.out.println("numMagicSquaresInside = " + numMagicSquaresInside);
    }
}
