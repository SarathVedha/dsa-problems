package tree;

import java.util.*;

public class TreeProblems {

    // LeetCode: 987. Vertical Order Traversal of a Binary Tree
    public static List<List<Integer>> verticalOrderTraversal(BinaryTree<Integer>.Node root) {

        // Vertical Order Traversal
        Map<Integer, TreeMap<Integer, PriorityQueue<Integer>>> verticalOrder = new TreeMap<>();

        preOrder(root, 0, 0, verticalOrder);

        List<List<Integer>> res = new LinkedList<>();
        for (int key : verticalOrder.keySet()) {

            List<Integer> list = new LinkedList<>();
            TreeMap<Integer, PriorityQueue<Integer>> tm = verticalOrder.get(key);
            for (int k : tm.keySet()) {
                PriorityQueue<Integer> pq = tm.get(k);
                while (!pq.isEmpty()) {
                    list.add(pq.poll());
                }
            }
            res.add(list);
        }
        return res;
    }

    // hd -> horizontal distance
    // hd = Root = 0, Left = -1, Right = +1
    // preOrder -> Root -> Left -> Right
    private static void preOrder(BinaryTree<Integer>.Node root, int hd, int level, Map<Integer, TreeMap<Integer, PriorityQueue<Integer>>> verticalOrder) {

        if (root == null) return;

        verticalOrder.putIfAbsent(hd, new TreeMap<>());
        verticalOrder.get(hd).putIfAbsent(level, new PriorityQueue<>());
        verticalOrder.get(hd).get(level).add(root.data);

        preOrder(root.left, (hd - 1), (level + 1), verticalOrder); // hd left -1
        preOrder(root.right, (hd + 1), (level + 1), verticalOrder); // hd right +1
    }

    // Using verticalOrderTraversal for Top View
    public static List<Integer> topView(BinaryTree<Integer>.Node root) {

        List<Integer> ans = new ArrayList<>();
        if (root == null) return ans;

        Map<Integer, List<Integer>> verticalMap = new TreeMap<>();
        preOrder(root, 0, verticalMap);

        verticalMap.forEach((key, value) -> ans.add(value.getFirst()));

        return ans;
    }

    // Using verticalOrderTraversal for Bottom View
    public static List<Integer> bottomView(BinaryTree<Integer>.Node root) {

        List<Integer> ans = new ArrayList<>();
        if (root == null) return ans;

        Map<Integer, List<Integer>> verticalOrder = new TreeMap<>();
        preOrder(root, 0, verticalOrder);

        verticalOrder.forEach((key, value) -> ans.add(value.getLast()));

        return ans;
    }

    private static void preOrder(BinaryTree<Integer>.Node root, int hd, Map<Integer, List<Integer>> verticalMap) {

        if (root == null) return;

        verticalMap.computeIfAbsent(hd, key -> new ArrayList<>()).add(root.data);
        preOrder(root.left, (hd - 1), verticalMap);
        preOrder(root.right, (hd + 1), verticalMap);
    }

    // LeetCode: 102. Binary Tree Level Order Traversal
    // Also Called as BFS -> Breadth-First Search
    public static List<List<Integer>> levelOrder(BinaryTree<Integer>.Node root) {

        List<List<Integer>> ans = new ArrayList<>();
        Queue<BinaryTree<Integer>.Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {

            int level = queue.size();
            List<Integer> currentLevel = new ArrayList<>(level);
            for (int i = 0; i < level; i++) {

                if (queue.peek() != null && queue.peek().left != null) queue.offer(queue.peek().left);
                if (queue.peek() != null && queue.peek().right != null) queue.offer(queue.peek().right);
                if (queue.peek() != null) currentLevel.add(queue.poll().data);
            }
            ans.add(currentLevel);
        }

        return ans;
    }

    // GFG: Left View of Binary Tree, Using BFS or level order for Left View
    public static List<Integer> leftView(BinaryTree<Integer>.Node root) {

        List<Integer> ans = new ArrayList<>();

        Queue<BinaryTree<Integer>.Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {

            int level = queue.size();

            for (int i = 0; i < level; i++) {

                BinaryTree<Integer>.Node poll = queue.poll();

                // first value
                if (poll != null && i == 0) {

                    ans.add(poll.data);
                }

                if (poll != null && poll.left != null) queue.offer(poll.left);
                if (poll != null && poll.right != null) queue.offer(poll.right);
            }
        }

        return ans;
    }

    // GFG: Right View of Binary Tree, Using BFS or level order for Right View
    public static List<Integer> rightView(BinaryTree<Integer>.Node root) {

        List<Integer> ans = new ArrayList<>();

        Queue<BinaryTree<Integer>.Node> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {

            int level = queue.size();

            for (int i = 0; i < level; i++) {

                BinaryTree<Integer>.Node poll = queue.poll();

                // last value
                if (poll != null && (i == level - 1)) {

                    ans.add(poll.data);
                }

                if (poll != null && poll.left != null) queue.offer(poll.left);
                if (poll != null && poll.right != null) queue.offer(poll.right);
            }
        }

        return ans;
    }

    // LeetCode: 100. Same Tree
    public static boolean isSameTree(BinaryTree<Integer>.Node p, BinaryTree<Integer>.Node q) {

        if (p == null || q == null) return p == q;

        if (!p.data.equals(q.data)) return false;

        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    // LeetCode: 101. Symmetric Tree
    public static boolean isSymmetric(BinaryTree<Integer>.Node root) {

        if (root == null) return true;

        return isSymmetric(root.left, root.right);
    }

    private static boolean isSymmetric(BinaryTree<Integer>.Node left, BinaryTree<Integer>.Node right) {

        if (left == null || right == null) return left == right;

        if (!left.data.equals(right.data)) return false;

        return isSymmetric(left.left, right.right) && isSymmetric(left.right, right.left);
    }

    // LeetCode: 572. Subtree of Another Tree
    public static boolean isSubtree(BinaryTree<Integer>.Node root, BinaryTree<Integer>.Node subRoot) {

        if (root == null) return false;

        if (isSameTree(root, subRoot)) return true;

        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    // LeetCode: 104. Maximum Depth of Binary Tree
    public static int maxDepth(BinaryTree<Integer>.Node root) {

        // using post-order traversal -> Left, Right, Node
        if (root == null) return 0;
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);

        return Math.max(left, right) + 1;
    }

    // LeetCode: 110. Balanced Binary Tree
    public static boolean isBalanced(BinaryTree<Integer>.Node root) {

        return isBalancedHeight(root) != -1;
    }

    private static int isBalancedHeight(BinaryTree<Integer>.Node root) {

        if (root == null) return 0;

        int left = isBalancedHeight(root.left);
        if (left == -1) return -1;
        int right = isBalancedHeight(root.right);
        if (right == -1) return -1;

        if (Math.abs((left - right)) > 1) return -1;
        return Math.max(left, right) + 1;
    }

    // LeetCode: 103. Binary Tree Zigzag Level Order Traversal
    // Using BFS -> Breadth-First Search
    public static List<List<Integer>> zigzagLevelOrder(BinaryTree<Integer>.Node root) {

        List<List<Integer>> ans = new ArrayList<>();

        Queue<BinaryTree<Integer>.Node> queue = new LinkedList<>();
        queue.offer(root);

        boolean leftToRight = true;
        while (!queue.isEmpty()) {

            int level = queue.size();
            List<Integer> currentLevel = new ArrayList<>(level);

            for (int i = 0; i < level; i++) {

                BinaryTree<Integer>.Node poll = queue.poll();

                if (poll != null) {

                    if (leftToRight) {

                        currentLevel.add(poll.data);
                    } else {

                        currentLevel.addFirst(poll.data);
                    }

                    if (poll.left != null) queue.offer(poll.left);
                    if (poll.right != null) queue.offer(poll.right);
                }
            }

            leftToRight = !leftToRight;
            ans.add(currentLevel);
        }

        return ans;
    }

    // LeetCode: 236. Lowest Common Ancestor of a Binary Tree
    public static BinaryTree<Integer>.Node lowestCommonAncestor(BinaryTree<Integer>.Node root, BinaryTree<Integer>.Node p, BinaryTree<Integer>.Node q) {

        // post order -> Left,Right,Root
        if (root == null || root == p || root == q) return root;

        BinaryTree<Integer>.Node left = lowestCommonAncestor(root.left, p, q);
        BinaryTree<Integer>.Node right = lowestCommonAncestor(root.right, p, q);

        if (left == null) return right;
        else if (right == null) return left;
        else return root;
    }

    // LeetCode: 235. Lowest Common Ancestor of a Binary Search Tree
    public static BinaryTree<Integer>.Node lowestCommonAncestorSearch(BinaryTree<Integer>.Node root, BinaryTree<Integer>.Node p, BinaryTree<Integer>.Node q) {

        // post order -> Left,Right,Root
        if (root == null) return null;

        // Binary Search Tree will be right greater value,
        // left small value than the root
        if (root.data < p.data && root.data < q.data) {

            return lowestCommonAncestorSearch(root.right, p, q);
        }

        if (root.data > p.data && root.data > q.data) {

            return lowestCommonAncestorSearch(root.left, p, q);
        }

        return root;
    }

    private static int counter = 1;
    private static int ans = 0;
    // LeetCode: 230. Kth Smallest Element in a BST
    public static int kthSmallest(BinaryTree<Integer>.Node root, int k) {

        inOrder(root, k);
        return ans;
    }

    private static void inOrder(BinaryTree<Integer>.Node root, int k) {

        if (root == null) return;

        inOrder(root.left, k);

        if (counter == k) ans = root.data;
        counter++;

        inOrder(root.right, k);
    }

    // LeetCode: 98. Validate Binary Search Tree
    public static boolean isValidBST(BinaryTree<Integer>.Node root) {

        return isValidBST(root, Long.MAX_VALUE, Long.MIN_VALUE);
    }

    private static boolean isValidBST(BinaryTree<Integer>.Node root, long maxValue, long minValue) {

        if (root == null) return true;

        if (root.data <= minValue || root.data >= maxValue) return false;

        boolean left = isValidBST(root.left, root.data, minValue);
        boolean right = isValidBST(root.right, maxValue, root.data);

        return left && right;
    }


    public static void main(String[] args) {

        // [3,9,20,null,null,15,7]
        BinaryTree<Integer> integerBinaryTree = new BinaryTree<>(3);
        integerBinaryTree.insertLeft(integerBinaryTree.root, 9);
        integerBinaryTree.insertRight(integerBinaryTree.root, 20);

        integerBinaryTree.insertLeft(integerBinaryTree.root.right, 15);
        integerBinaryTree.insertRight(integerBinaryTree.root.right, 7);

        List<List<Integer>> verticalOrderTraversal = verticalOrderTraversal(integerBinaryTree.root);
        System.out.println("verticalOrderTraversal = " + verticalOrderTraversal);

        List<Integer> topView = topView(integerBinaryTree.root);
        System.out.println("topView = " + topView);

        List<Integer> bottomView = bottomView(integerBinaryTree.root);
        System.out.println("bottomView = " + bottomView);

        List<List<Integer>> levelOrder = levelOrder(integerBinaryTree.root);
        System.out.println("levelOrder = " + levelOrder);

        List<Integer> leftView = leftView(integerBinaryTree.root);
        System.out.println("leftView = " + leftView);

        List<Integer> rightView = rightView(integerBinaryTree.root);
        System.out.println("rightView = " + rightView);

        BinaryTree<Integer> integerBinaryTree2 = new BinaryTree<>(3);
        integerBinaryTree2.insertLeft(integerBinaryTree2.root, 9);
        integerBinaryTree2.insertRight(integerBinaryTree2.root, 20);

        integerBinaryTree2.insertLeft(integerBinaryTree2.root.right, 15);
        integerBinaryTree2.insertRight(integerBinaryTree2.root.right, 7);

        boolean sameTree = isSameTree(integerBinaryTree.root, integerBinaryTree2.root);
        System.out.println("sameTree = " + sameTree);

        BinaryTree<Integer> integerBinaryTree3 = new BinaryTree<>(1);
        integerBinaryTree3.insertLeft(integerBinaryTree3.root, 2);
        integerBinaryTree3.insertRight(integerBinaryTree3.root, 2);

        integerBinaryTree3.insertLeft(integerBinaryTree3.root.left, 3);
        integerBinaryTree3.insertRight(integerBinaryTree3.root.left, 4);

        integerBinaryTree3.insertLeft(integerBinaryTree3.root.right, 4);
        integerBinaryTree3.insertRight(integerBinaryTree3.root.right, 3);

        boolean symmetric = isSymmetric(integerBinaryTree3.root);
        System.out.println("symmetric = " + symmetric);

        boolean subtree = isSubtree(integerBinaryTree3.root, integerBinaryTree3.root.left);
        System.out.println("subtree = " + subtree);

        int maxDepth = maxDepth(integerBinaryTree.root);
        System.out.println("maxDepth = " + maxDepth);

        boolean balanced = isBalanced(integerBinaryTree3.root);
        System.out.println("balanced = " + balanced);

        List<List<Integer>> zigzagLevelOrder = zigzagLevelOrder(integerBinaryTree.root);
        System.out.println("zigzagLevelOrder = " + zigzagLevelOrder);

        BinaryTree<Integer>.Node lowestCommonAncestor = lowestCommonAncestor(integerBinaryTree.root, integerBinaryTree.root.left, integerBinaryTree.root.right);
        System.out.println("lowestCommonAncestor = " + lowestCommonAncestor.data);

        BinaryTree<Integer>.Node lowestCommonAncestorSearch = lowestCommonAncestorSearch(integerBinaryTree.root, integerBinaryTree.root.left, integerBinaryTree.root.right);
        System.out.println("lowestCommonAncestorSearch = " + lowestCommonAncestorSearch.data);

        int kthSmallest = kthSmallest(integerBinaryTree.root, 1);
        System.out.println("kthSmallest = " + kthSmallest);
    }
}
