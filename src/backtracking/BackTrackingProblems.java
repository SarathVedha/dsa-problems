package backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BackTrackingProblems {

    // LeetCode: 46. Permutations
    public static List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        permuteBacktrack(ans, nums, new boolean[nums.length], temp);
        return ans;
    }

    private static void permuteBacktrack(List<List<Integer>> ans, int[] nums, boolean[] used, List<Integer> temp) {

        if (temp.size() == nums.length) {

            // Added with new ArrayList because we are using same temp object for backtracking
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (!used[i]) {

                used[i] = true;
                temp.add(nums[i]);
                permuteBacktrack(ans, nums, used, temp);

                //BackTracking
                temp.removeLast();
                used[i] = false;
            }
        }
    }

    // LeetCode: 78. Subsets
    public static List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        subsetsBackTrack(ans, nums, 0, temp);

        return ans;
    }

    private static void subsetsBackTrack(List<List<Integer>> ans, int[] nums, int pos, List<Integer> temp) {

        ans.add(new ArrayList<>(temp));
        for (int i = pos; i < nums.length; i++) {

            temp.add(nums[i]);
            subsetsBackTrack(ans, nums, (i + 1), temp);
            temp.removeLast();
        }
    }

    // LeetCode: 39. Combination Sum
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        combinationSumBackTrack(ans, candidates, 0, target, temp);
        return ans;
    }

    private static void combinationSumBackTrack(List<List<Integer>> ans, int[] candidates, int pos, int target, List<Integer> temp) {

        if (target < 0) {

            return;
        }

        if (target == 0) {

            ans.add(new ArrayList<>(temp));
        }

        for (int i = pos; i < candidates.length; i++) {

            temp.add(candidates[i]);
            combinationSumBackTrack(ans, candidates, i, (target - candidates[i]), temp);
            temp.removeLast();
        }
    }

    // LeetCode: 37. Sudoku Solver
    public static void solveSudoku(char[][] board) {

        sudokuBackTrack(board);
    }

    private static boolean sudokuBackTrack(char[][] board) {

        for (int row = 0; row < board.length; row++) {

            for (int col = 0; col < board[row].length; col++) {

                if ('.' == board[row][col]) {

                    for (char c = '1'; c <= '9'; c++) {

                        if (isValidSudoku(board, row, col, c)) {

                            board[row][col] = c; // setting the value
                            // recursion for rest
                            if (sudokuBackTrack(board)) {

                                return true;
                            }
                            // backtrack
                            board[row][col] = '.';
                        }
                    }
                    // no valid number found
                    return false;
                }
            }
        }

        return true; // all cells filled loop ended.
    }

    private static boolean isValidSudoku(char[][] board, int row, int col, char c) {

        // checking current row with all cols
        for (int i = 0; i < 9; i++) {

            if (board[row][i] == c) {

                return false;
            }
        }

        // checking current col with all rows
        for (int i = 0; i < 9; i++) {

            if (board[i][col] == c) {

                return false;
            }
        }

        // checking current square box 3*3 matrix box
        int boxRowStart = 3 * (row / 3);
        int boxColStart = 3 * (col / 3);

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[boxRowStart + i][boxColStart + j] == c) {

                    return false;
                }
            }
        }

        return true;
    }

    // LeetCode: 51. N-Queens
    public static List<List<String>> solveNQueens(int n) {

        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];

        // fill with dots
        for (char[] chars : board) {

            Arrays.fill(chars, '.');
        }

        solveNQueensBackTrack(ans, 0, board, n);

        return ans;
    }

    private static void solveNQueensBackTrack(List<List<String>> ans, int col, char[][] board, int n) {

        // Base Condition
        if (col == n) {

            // If we reach last col means solved.
            ans.add(constructNQueens(board));
            return;
        }

        for (int row = 0; row < n; row++) {

            if (isValidNQueens(board, row, col, n)) {

                board[row][col] = 'Q';
                solveNQueensBackTrack(ans, (col + 1), board, n);
                board[row][col] = '.';
            }
        }
    }

    private static boolean isValidNQueens(char[][] board, int row, int col, int n) {

        // check previous cols
        for (int i = 0; i < col; i++) {

            if (board[row][i] == 'Q') {

                return false;
            }
        }

        // check upper left rows, cols
        for (int i = 1; row - i >= 0 && col - i >= 0; i++) {

            if (board[row - i][col - i] == 'Q') {

                return false;
            }
        }

        // check lower left rows, cols
        for (int i = 1; row + i < n && col - i >= 0; i++) {

            if (board[row + i][col - i] == 'Q') {

                return false;
            }
        }

        return true;
    }

    private static List<String> constructNQueens(char[][] board) {

        List<String> rows = new ArrayList<>();
        for (char[] row : board) {

            // Adding All Rows as string
            rows.add(String.valueOf(row));
        }

        return rows;
    }

    public static void main(String[] args) {

        List<List<Integer>> permute = permute(new int[]{1, 2, 3});
        System.out.println("permute = " + permute);

        List<List<Integer>> subsets = subsets(new int[]{1, 2, 3});
        System.out.println("subsets = " + subsets);

        List<List<Integer>> combinationSum = combinationSum(new int[]{2, 3, 6, 7}, 7);
        System.out.println("combinationSum = " + combinationSum);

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
        solveSudoku(board);
        System.out.println("board = " + Arrays.deepToString(board));

        List<List<String>> solveNQueens = solveNQueens(4);
        System.out.println("solveNQueens = " + solveNQueens);
    }
}
