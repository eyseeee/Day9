package Day9;

public class MinNode {
	static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }
	static int max=Integer.MAX_VALUE;
	static int mini(Node n) {
		if(n==null) return max;
		max = Math.min(max,n.data);
		mini(n.left);
		mini(n.right);
		return max;
	}
	public static void main(String[] args) {
		Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        
        System.out.println(mini(root));
	}
}
