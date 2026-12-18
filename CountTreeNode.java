package Day9;

public class CountTreeNode {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int count(Node node) {
        if (node == null) return 0;
        return 1 + count(node.left) + count(node.right);
    }

    static int leaf(Node node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return leaf(node.left) + leaf(node.right);
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        System.out.println("Number of nodes = " + count(root));
        System.out.println("Number of leaves = " + leaf(root));
    }
}