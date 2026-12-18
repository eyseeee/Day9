package Day9;

public class InternalCount {
	static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }
	static int internal(Node n) {
		if(n==null||(n.left==null&&n.right==null)) return 0;
		return 1+internal(n.left)+internal(n.right);
	}
	public static void main(String[] args) {
		Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        
        System.out.println(internal(root));
	}
}
