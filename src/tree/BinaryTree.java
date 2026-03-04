package tree;

import java.util.*;

public class BinaryTree<T> {

    /*
    Max node in full tree level of h: 2⁰+2¹+...+2^h, S= 2^h+1 -1.
    Min nodes in full tree of h: h+1

    Max height of btree with n nodes: n-1.
    Min height of btree with n nodes: log2(n+1)-1 . Take ciel value.
    */

    Node root;
    /*
     * Three Types Tree Traversals or Walk
     * 1. PreOrder -> Root, Left, Right
     * 2. InOrder -> Left, Root, Right
     * 3. PostOrder -> Left, Right, Root
     * By Using Recursion Calls.
     * */
    int preOrder;
    int preOrderMethodCall;
    int inOrder;
    int inOrderMethodCall;
    int postOrder;
    int postOrderMethodCall;

    public BinaryTree(T initialData) {

        this.root = new Node(initialData);
    }

    public void insertLeft(Node node, T data) {

        node.left = new Node(data);
    }

    public void insertRight(Node node, T data) {

        node.right = new Node(data);
    }

    public void preOrder(Node root) {

        preOrderMethodCall++;
        if (root != null) {

            // PreOrder -> Root, Left, Right
            System.out.print(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);
            preOrder++;
        }
    }

    public void inOrder(Node root) {

        inOrderMethodCall++;
        if (root != null) {

            // Inorder -> Left, Root, Right
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);
            inOrder++;
        }
    }

    public void postOrder(Node root) {

        postOrderMethodCall++;
        if (root != null) {

            // PostOrder -> Left, Right, Root
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data + " ");
            postOrder++;
        }
    }

    // Vertical Order Traversal
    public List<List<T>> verticalOrder(Node root) {

        Map<Integer, List<T>> verticalOrder = new TreeMap<>();

        preOrder(root, 0, verticalOrder);

        return new ArrayList<>(verticalOrder.values());
    }

    // hd -> horizontal distance
    // hd = Root = 0, Left = -1, Right = +1
    // preOrder -> Root -> Left -> Right
    private void preOrder(Node root, int hd, Map<Integer, List<T>> verticalOrder) {

        if (root == null) {

            return;
        }

        // Adding Root Node Value
        verticalOrder.computeIfAbsent(hd, key -> new ArrayList<>()).add(root.data);
        preOrder(root.left, (hd - 1), verticalOrder); // hd left -1
        preOrder(root.right, (hd + 1), verticalOrder); // hd right +1
    }

    // BFS -> Breadth First Search
    public static List<List<Integer>> levelOrder(BinaryTree<Integer>.Node root) {

        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) return ans;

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

    public class Node {

        final T data;
        Node left, right;

        Node(T data) {

            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
}
