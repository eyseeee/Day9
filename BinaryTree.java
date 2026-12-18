package Day9;


public class BinaryTree {
	static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
	void add(Node root,int val){
		if(root!=null) {
			if(val<root.data) {
				root.left = new Node(val); 
			}
			else if(val>root.data){
				root.right = new Node(val);
			}
		}
	}
	void walk(Node n) {	
	   	if(n==null) return;
	    walk(n.left);
	   	System.out.println(n.data);
	   	walk(n.right);
	    
	}
	public static void main(String[] args) {
		Node root = new Node(2);
        root.add(root,1);
        root.add(root,3);
        root.walk(root);
        root.add(root,4);
        root.walk(root);
        
        //System.out.println(add(root));
	}
}
}

