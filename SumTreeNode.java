package Day9;

public class SumTreeNode {
	
	static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }
	static int sum=0;
	static int sum(Node node) {
		if(node!=null) {
			sum = sum+node.data;
			sum(node.left);
			sum(node.right);
		}
		return sum;
	}
	static int sumrec(Node node) {
		if(node==null) return 0;
		return sumrec(node.left)+sumrec(node.right)+node.data;
	}
	public static void main(String[] args) {
		Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        
        System.out.println(sumrec(root));
	}
}
