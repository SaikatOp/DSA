package tree;

import java.util.LinkedList;
import java.util.Queue;

class Node<T extends Comparable<T>> {
    T data;
    Node<T> left, right;

    Node(T data) {
        this.data = data;
        left = right = null;
    }
}

class Tree {

    public static <T extends Comparable<T>> void inOrder(Node<T> root) {
        if (root != null) {
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);
        }
    }

    public static <T extends Comparable<T>> void preOrder(Node<T> root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);
        }
    }

    public static <T extends Comparable<T>> void postOrder(Node<T> root) {
        if (root != null) {
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data + " ");
        }
    }

    public static <T extends Comparable<T>> void levelOrder(Node<T> root) {
        if (root == null) return;

        Queue<Node<T>> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            Node<T> curr = q.poll();
            System.out.print(curr.data + " ");

            if (curr.left != null)
                q.add(curr.left);
            if (curr.right != null)
                q.add(curr.right);
        }
    }

    public static <T extends Comparable<T>> int heightOf(Node<T> root) {
        if (root == null)
            return -1;

        int lh = heightOf(root.left);
        int rh = heightOf(root.right);

        return Math.max(lh, rh) + 1;
    }

    public static <T extends Comparable<T>> void printKDist(Node<T> root, int k) {
        if (root == null)
            return;

        if (k == 0) {
            System.out.print(root.data + " ");
            return;
        }

        printKDist(root.left, k - 1);
        printKDist(root.right, k - 1);
    }

    public static <T extends Comparable<T>> int findSize(Node<T> root) {
        if (root == null)
            return 0;

        return 1 + findSize(root.left) + findSize(root.right);
    }

    public static <T extends Comparable<T>> T maxNode(Node<T> root) {
        if (root == null)
            return null;

        T max = root.data;

        T leftMax = maxNode(root.left);
        T rightMax = maxNode(root.right);

        if (leftMax != null && leftMax.compareTo(max) > 0)
            max = leftMax;

        if (rightMax != null && rightMax.compareTo(max) > 0)
            max = rightMax;

        return max;
    }
}

public class TreeTraversal {
    public static void main(String[] args) {

        Node<Integer> root = new Node<>(10);
        root.left = new Node<>(20);
        root.right = new Node<>(30);
        root.left.left = new Node<>(40);
        root.right.left = new Node<>(50);
        root.right.right = new Node<>(60);

        System.out.print("In Order : ");
        Tree.inOrder(root);
        System.out.println();

        System.out.print("Pre Order : ");
        Tree.preOrder(root);
        System.out.println();

        System.out.print("Post Order : ");
        Tree.postOrder(root);
        System.out.println();

        System.out.print("Level Order : ");
        Tree.levelOrder(root);
        System.out.println();

        System.out.println("Size of Tree : " + Tree.findSize(root));
        System.out.println("Max Node : " + Tree.maxNode(root));
        System.out.println("Height : " + Tree.heightOf(root));

        System.out.println("Nodes at distance 2:");
        Tree.printKDist(root, 2);
    }
}
