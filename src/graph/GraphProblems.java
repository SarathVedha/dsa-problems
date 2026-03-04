package graph;

import java.util.*;

public class GraphProblems {

    // LeetCode: 733. Flood Fill
    public static int[][] floodFill(int[][] image, int sr, int sc, int color) {

        if (image[sr][sc] == color) return image;
        floodDFS(sr, sc, image, color, image[sr][sc]);
        return image;
    }

    private static void floodDFS(int row, int col, int[][] image, int color, int initialColor) {

        int rowLength = image.length;
        int colLength = image[0].length;

        if (row >= 0 && row < rowLength && col >= 0 && col < colLength && image[row][col] == initialColor) {

            image[row][col] = color;

//            dfs((row + 1), col, image, color, initialColor); // down
//            dfs(row, (col + 1), image, color, initialColor); // right
//            dfs((row - 1), col, image, color, initialColor); // up
//            dfs(row, (col - 1), image, color, initialColor); // left

            int[] dx = {1, 0, -1, 0}; // current row -> 1 -> down, 0 -> right -> -1 -> up ->  0 -> left
            int[] dy = {0, 1, 0, -1}; // current col -> 0 -> down, 1 -> right ->  0 -> up -> -1 -> left
            for (int i = 0; i < 4; i++) {

                floodDFS((row + dx[i]), (col + dy[i]), image, color, initialColor);
            }
        }
    }

    // LeetCode: 542. 01 Matrix
    public static int[][] updateMatrix(int[][] mat) {

        int n = mat.length;
        int m = mat[0].length;

        int[][] dist = new int[n][m];
        Queue<int[]> queue = new LinkedList<>();

        // Init distances and add all 0s to the queue
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < m; j++) {

                if (mat[i][j] == 0) {

                    queue.offer(new int[]{i, j});
                } else {

                    dist[i][j] = Integer.MAX_VALUE;
                }
            }
        }

        // Define directions for BFS
        int[] dx = {-1, 0, 1, 0}; // current row -> -1 -> up, 0 -> right -> 1 -> down -> 0 -> right
        int[] dy = {0, 1, 0, -1}; // current col ->  0 -> up, 1 -> right -> 0 -> down -> 1 -> right

        // Perform BFS
        while (!queue.isEmpty()) {

            int[] current = queue.poll();
            int row = current[0];
            int col = current[1];

            for (int d = 0; d < 4; d++) {

                int newRow = row + dx[d];
                int newCol = col + dy[d];

                if (newRow >= 0 && newRow < n && newCol >= 0 && newCol < m) {

                    int newDist = dist[row][col] + 1;

                    if (newDist < dist[newRow][newCol]) {

                        dist[newRow][newCol] = newDist;
                        queue.offer(new int[]{newRow, newCol});
                    }
                }
            }
        }

        return dist;
    }

    // LeetCode: 200. Number of Islands
    public static int numIslands(char[][] grid) {

        int rowLen = grid.length;
        int colLen = grid[0].length;
        int islands = 0;

        for (int row = 0; row < rowLen; row++) {

            for (int col = 0; col < colLen; col++) {

                if (grid[row][col] == '1') {

                    islands++;
                    visitIslandsDFS(row, col, grid);
                }
            }
        }

        return islands;
    }

    private static void visitIslandsDFS(int row, int col, char[][] grid) {

        int rowLen = grid.length;
        int colLen = grid[0].length;

        if (row >= 0 && row < rowLen && col >= 0 && col < colLen && grid[row][col] == '1') {

            grid[row][col] = '#'; // visited

            // Directions for DFS - means deep going using recursion
            int[] dx = {-1, 0, 1, 0};
            int[] dy = {0, 1, 0, -1};
            for (int i = 0; i < 4; i++) {

                visitIslandsDFS((row + dx[i]), (col + dy[i]), grid);
            }
        }
    }

    // LeetCode: 994. Rotting Oranges
    public static int orangesRotting(int[][] grid) {

        int rowLen = grid.length;
        int colLen = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int fresh = 0, time = 0;

        // Add all rotten oranges and count fresh.
        for (int row = 0; row < rowLen; row++) {

            for (int col = 0; col < colLen; col++) {

                if (grid[row][col] == 2) {

                    queue.offer(new int[] {row, col, 0});
                } else if (grid[row][col] == 1) {

                    fresh++;
                }
            }
        }

        // BFS means queue level order traversal
        int[] dx = {-1, 0, 1, 0};
        int[] dy = {0, 1, 0, -1};
        while (!queue.isEmpty()) {

            int[] current = queue.poll();
            int currentRow = current[0], currentCol = current[1], currentTime = current[2];
            time = Math.max(time, currentTime);

            for (int d = 0; d < 4; d++) {

                int newRow = currentRow + dx[d], newCol = currentCol + dy[d];
                if (newRow >= 0 && newRow < rowLen && newCol >= 0 && newCol < colLen && grid[newRow][newCol] == 1) {

                    fresh--;
                    grid[newRow][newCol] = 2; // visited
                    queue.offer(new int[] {newRow, newCol, (currentTime + 1)});
                }
            }
        }

        return fresh == 0 ? time : -1;
    }

    // LeetCode: 79. Word Search
    public static boolean exist(char[][] board, String word) {

        int rowLen = board.length, colLen = board[0].length;

        for (int row = 0; row < rowLen; row++) {

            for (int col = 0; col < colLen; col++) {

                if (board[row][col] == word.charAt(0) && wordDFS(row, col, 0, word, board)) {

                    return true;
                }
            }
        }

        return false;
    }

    private static boolean wordDFS(int row, int col, int start, String word, char[][] board) {

        if (word.length() <= start) return true;

        if (row < 0 || col < 0 || row >= board.length || col >= board[0].length
                || board[row][col] == '0' || board[row][col] != word.charAt(start)) {

            return false;
        }

        char temp = board[row][col];
        board[row][col] = '0'; // visited

        if (wordDFS(row + 1, col, start + 1, word, board) || wordDFS(row, col + 1, start + 1, word, board)
                || wordDFS(row - 1,  col, start + 1, word, board) || wordDFS(row, col - 1, start + 1, word, board)) {

            return true;
        }

        board[row][col] = temp;
        return false;
    }

    // LeetCode: 127. Word Ladder
    public static int ladderLength(String beginWord, String endWord, List<String> wordList) {

        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) {
            return 0;
        }

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        int depth = 1;

        // BFS
        while (!queue.isEmpty()) {

            int size = queue.size();
            for (int i = 0; i < size; i++) {

                String word = queue.poll();
                assert word != null;
                char[] charArray = word.toCharArray();

                for (int j = 0; j < charArray.length; j++) {

                    char original = charArray[j];
                    for (char c = 'a'; c <= 'z'; c++) {

                        if (c == original) {
                            continue;
                        }
                        charArray[j] = c;
                        String next = new String(charArray);
                        if (next.equals(endWord)) {

                            return depth + 1;
                        }
                        if (wordSet.contains(next)) {

                            queue.offer(next);
                            wordSet.remove(next);
                        }
                    }
                    charArray[j] = original; // rolled back to original char for nxt combinations.
                }
            }
            depth++;
        }

        return 0;
    }

    // LeetCode: 417. Pacific Atlantic Water Flow
    public static List<List<Integer>> pacificAtlantic(int[][] heights) {

        int rowLen = heights.length;
        int colLen = heights[0].length;

        boolean[][] pacific = new boolean[rowLen][colLen];
        boolean[][] atlantic = new boolean[rowLen][colLen];

        // Pacific DFS (top row and left column), Atlantic DFS (bottom row and right column)
        for (int i = 0; i < rowLen; i++) {

            pacificAtlanticDFS(heights, pacific, i, 0, heights[i][0]); // left
            pacificAtlanticDFS(heights, atlantic, i, (colLen - 1), heights[i][(colLen - 1)]); // right
        }

        for (int i = 0; i < colLen; i++) {

            pacificAtlanticDFS(heights, pacific, 0, i, heights[0][i]); // top
            pacificAtlanticDFS(heights, atlantic, (rowLen - 1), i, heights[(rowLen - 1)][i]); // bottom
        }

        List<List<Integer>> result = new ArrayList<>();
        for (int row = 0; row < rowLen; row++) {
            for (int col = 0; col < colLen; col++) {
                if (pacific[row][col] && atlantic[row][col]) {

                    result.add(List.of(row, col));
                }
            }
        }

        return result;
    }

    private static void pacificAtlanticDFS(int[][] heights, boolean[][] visited, int row, int col, int preHeight) {

        if (row < 0 || col < 0 || row >= heights.length || col >= heights[0].length
                || visited[row][col] || heights[row][col] < preHeight) return;

        visited[row][col] = true;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        for (int d = 0; d < 4; d++) {

            int newRow = row + dx[d], newCol = col + dy[d];
            pacificAtlanticDFS(heights, visited, newRow, newCol, heights[row][col]);
        }
    }

    // GFG: Topological sort
    public static ArrayList<Integer> topoSort(int V, int[][] edges) {

        ArrayList<Integer>[] adj = new ArrayList[V];

        for (int i = 0; i < V; i++) {
            adj[i] = new ArrayList<>();
        }

        int[] indegrees = new int[V];
        for (int[] edge : edges) {

            adj[edge[0]].add(edge[1]);
            indegrees[edge[1]]++;
        }

        // BFS
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if (indegrees[i] == 0) {

                queue.add(i);
            }
        }

        ArrayList<Integer> result = new ArrayList<>();
        while (!queue.isEmpty()) {

            Integer node = queue.poll();
            result.add(node);

            for (Integer neighbor : adj[node]) {

                indegrees[neighbor]--;
                if (indegrees[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        return result;
    }

    // LeetCode: 207. Course Schedule
    public static boolean canFinish(int numCourses, int[][] prerequisites) {

        int[] indegrees = new int[numCourses];
        List<List<Integer>> adjList = new ArrayList<>();

        // init adjacency list
        for (int i = 0; i < numCourses; i++) {

            adjList.add(new ArrayList<>());
        }

        // Fill indegree array and adjList
        for (int[] prerequisite : prerequisites) {

            adjList.get(prerequisite[1]).add(prerequisite[0]);
            indegrees[prerequisite[0]]++;
        }

        // BFS
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {

            if (indegrees[i] == 0) {
                queue.add(i);
            }
        }

        int count = 0;
        while (!queue.isEmpty()) {

            Integer node = queue.poll();
            count++;
            for (Integer neighbor : adjList.get(node)) {
                indegrees[neighbor]--;
                if (indegrees[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        // if all courses are competed
        return count == numCourses;
    }

    // LeetCode: 210. Course Schedule II
    public static int[] findOrder(int numCourses, int[][] prerequisites) {

        int[] indegrees = new int[numCourses];
        List<List<Integer>> adjList = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int[] prerequisite : prerequisites) {

            adjList.get(prerequisite[1]).add(prerequisite[0]);
            indegrees[prerequisite[0]]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {

            if (indegrees[i] == 0) {
                queue.add(i);
            }
        }

        int count = 0;
        int[] order = new int[numCourses];
        while (!queue.isEmpty()) {

            Integer node = queue.poll();
            order[count++] = node;
            for (Integer neighbor : adjList.get(node)) {

                indegrees[neighbor]--;
                if (indegrees[neighbor] == 0) {

                    queue.add(neighbor);
                }
            }
        }

        return count == numCourses ? order : new int[0];
    }

    // LeetCode: 547. Number of Provinces
    public static int findCircleNum(int[][] isConnected) {

        int rowLen = isConnected.length;
        boolean[] visited = new boolean[rowLen];

        int count = 0;
        for (int i = 0; i < rowLen; i++) {

            if (!visited[i]) {

                count++;
                circleDFS(i, isConnected, visited);
            }
        }

        return count;
    }

    private static void circleDFS(int i, int[][] isConnected, boolean[] visited) {

        for (int j = 0; j < isConnected[i].length; j++) {

            if (!visited[j] && isConnected[i][j] != 0) {

                visited[j] = true;
                circleDFS(j, isConnected, visited);
            }
        }
    }

    // GFG: Connected Components in an Undirected Graph
    public static ArrayList<ArrayList<Integer>> getComponents(int V, int[][] edges) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // edges is undirected graph
        for (int[] edge : edges) {

            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[V];
        ArrayList<ArrayList<Integer>> components = new ArrayList<>();

        for (int i = 0; i < V; i++) {

            if (!visited[i]) {

                ArrayList<Integer> component = new ArrayList<>();
                componentDFS(i, adj, visited, component);
                components.add(component);
            }
        }

        return components;
    }

    private static void componentDFS(int i, ArrayList<ArrayList<Integer>> adj, boolean[] visited, ArrayList<Integer> component) {

        visited[i] = true;
        component.add(i);
        for (Integer neighbor : adj.get(i)) {

            if (!visited[neighbor]) {
                componentDFS(neighbor, adj, visited, component);
            }
        }
    }

    // LeetCode: 329. Longest Increasing Path in a Matrix
    public static int longestIncreasingPath(int[][] matrix) {

        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;

        int rowLen = matrix.length;
        int colLen = matrix[0].length;

        // dp - dynamic programing means caching the values and reuse it
        int[][] cache = new int[rowLen][colLen];
        int longestPath = 0;

        for (int row = 0; row < rowLen; row++) {

            for (int col = 0; col < colLen; col++) {

                int longest = longestPathDFS(row, col, rowLen, colLen, matrix, cache);
                longestPath = Math.max(longestPath, longest);
            }
        }

        return longestPath;
    }

    private static int longestPathDFS(int row, int col, int rowLen, int colLen, int[][] matrix, int[][] cache) {

        // returning cache value if already visited and computed
        if (cache[row][col] > 0) return cache[row][col];

        // dfs
        int[][] directions = new int[][]{{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        int max = 0;
        for (int[] direction : directions) {

            int newRow = row + direction[0];
            int newCol = col + direction[1];
            if (newRow >= 0 && newRow < rowLen && newCol >= 0 && newCol < colLen
                    // new row should be greater than current row
                    && matrix[newRow][newCol] > matrix[row][col]) {

                int longestPathDFS = longestPathDFS(newRow, newCol, rowLen, colLen, matrix, cache);
                max = Math.max(max, longestPathDFS);
            }
        }

        cache[row][col] = (max + 1);
        return cache[row][col];
    }

    // LeetCode: 787. Cheapest Flights Within K Stops
    public static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] flight : flights) {
            adj.get(flight[0]).add(new int[]{flight[1], flight[2]});
        }

        // BFS
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[] {src, 0});

        int[] minCost = new int[n];
        Arrays.fill(minCost, Integer.MAX_VALUE);

        int stop = 0;
        while (!queue.isEmpty() && stop <= k) {

            int size = queue.size();
            while (size-- > 0) {

                int[] current = queue.poll();
                for (int[] neighbours : adj.get(current[0])) {

                    int price = neighbours[1];
                    int neighbourNode = neighbours[0];

                    // check if its min cost
                    if ((price + current[1]) >= minCost[neighbourNode]) {

                        continue;
                    }

                    minCost[neighbourNode] = (price + current[1]);
                    queue.offer(new int[] {neighbourNode, minCost[neighbourNode]});
                }
            }
            stop++;
        }

        return minCost[dst] == Integer.MAX_VALUE ? -1 : minCost[dst];
    }

    // LeetCode: 721. Accounts Merge
    public static List<List<String>> accountsMerge(List<List<String>> accounts) {

        Map<String, List<String>> adj = new HashMap<>();

        for (List<String> account : accounts) {

            String firstEmail = account.get(1);
            int size = account.size();
            for (int index = 2; index < size; index++) {

                String email = account.get(index);
                if (!adj.containsKey(firstEmail)) {
                    adj.put(firstEmail, new ArrayList<>());
                }
                adj.get(firstEmail).add(email);

                if (!adj.containsKey(email)) {
                    adj.put(email, new ArrayList<>());
                }
                adj.get(email).add(firstEmail);
            }
        }

        System.out.println("adj = " + adj);

        // DFS
        Set<String> visited = new HashSet<>();
        List<List<String>> result = new ArrayList<>();

        for (List<String> account : accounts) {

            String name = account.getFirst();
            String firstEmail = account.get(1);

            if (!visited.contains(firstEmail)) {

                List<String> mergedAccounts = new ArrayList<>();
                mergedAccounts.add(name);
                accountsMergeDFS(firstEmail, mergedAccounts, adj, visited);
                Collections.sort(mergedAccounts.subList(1, mergedAccounts.size()));
                result.add(mergedAccounts);
            }
        }

        return result;
    }

    private static void accountsMergeDFS(String email, List<String> mergedAccounts, Map<String, List<String>> adj, Set<String> visited) {

        visited.add(email);
        mergedAccounts.add(email);

        if (adj.containsKey(email)) {

            for (String neighbour : adj.get(email)) {

                if (!visited.contains(neighbour)) {
                    accountsMergeDFS(neighbour, mergedAccounts, adj, visited);
                }
            }
        }
    }

    public static void main(String[] args) {

        int[][] image = {
                {1, 1, 1},
                {1, 1, 0},
                {1, 0, 1}
        };
        int[][] floodFill = floodFill(image, 1, 1, 2);
        System.out.println("floodFill = " + Arrays.deepToString(floodFill));

        int[][] mat = {
                {0, 0, 0},
                {0, 1, 0},
                {1, 1, 1}
        };
        int[][] updateMatrix = updateMatrix(mat);
        System.out.println("updateMatrix = " + Arrays.deepToString(updateMatrix));

        char[][] isLands = {
                {'1', '1', '1', '1', '0'},
                {'1', '1', '0', '1', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '0', '0', '0'}
        };
        int numIslands = numIslands(isLands);
        System.out.println("numIslands = " + numIslands);

        int[][] oranges = {
                {2, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
        };
        int orangesRotting = orangesRotting(oranges);
        System.out.println("orangesRotting = " + orangesRotting);

        char[][] words = {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}
        };
        boolean exist = exist(words, "ABCCED");
        System.out.println("exist = " + exist);

        int ladderLength = ladderLength("hot", "dog", List.of("hot", "dog"));
        System.out.println("ladderLength = " + ladderLength);

        int[][] heights = {
                {1, 2, 2, 3, 5},
                {3, 2, 3, 4, 4},
                {2, 4, 5, 3, 1},
                {6, 7, 1, 4, 5},
                {5, 1, 1, 2, 4}
        };
        List<List<Integer>> pacificAtlantic = pacificAtlantic(heights);
        System.out.println("pacificAtlantic = " + pacificAtlantic);

        int[][] edges = {
                {3, 0},
                {1, 0},
                {2, 0}
        };
        ArrayList<Integer> topoSort = topoSort(4, edges);
        System.out.println("topoSort = " + topoSort);

        int[][] courses = {
                {1, 0}
        };
        boolean canFinish = canFinish(2, courses);
        System.out.println("canFinish = " + canFinish);

        int[] order = findOrder(2, courses);
        System.out.println("order = " + Arrays.toString(order));

        int[][] isConnected = {
                {1, 1, 0},
                {1, 1, 0},
                {0, 0, 1}
        };
        int circleNum = findCircleNum(isConnected);
        System.out.println("circleNum = " + circleNum);

        int[][] components = {
                {0, 1},
                {2, 1},
                {3, 4}
        };
        ArrayList<ArrayList<Integer>> getComponents = getComponents(5, components);
        System.out.println("getComponents = " + getComponents);

        int[][] matrixPath = {
                {9, 9, 4},
                {6, 6, 8},
                {2, 1, 1}
        };
        int longestIncreasingPath = longestIncreasingPath(matrixPath);
        System.out.println("longestIncreasingPath = " + longestIncreasingPath);

        int[][] flightsPath = {
                {0, 1, 100},
                {1, 2, 100},
                {2, 0, 100},
                {1, 3, 600},
                {2, 3, 200}
        };
        int cheapestPrice = findCheapestPrice(4, flightsPath, 0, 3, 1);
        System.out.println("cheapestPrice = " + cheapestPrice);


    }
}
