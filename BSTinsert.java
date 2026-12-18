package Day9;

public class BSTinsert {
	//Insert and searching
	static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    void add(Node root,int val) {
    	if(root!=null) {
    		if(root.left==null) {
    			if(val<root.data) {
    				root.left = new Node(val); 
    			}
    		}
    		if(root.right==null) {
    			if(val>root.data) {
    				root.right = new Node(val);
    			}
    		}
    	}
    }
    boolean search(Node root,int target) {
    	if(root!=null) {
    		if(target==root.data) return true;
    		if(target<root.data) {
    			search(root.left,target);
    		}
    		else if(target>root.data) {
    			search(root.right,target);
    		}
    	}
    	return false;
    	}
    }
	
	public static void main(String[] args) {
		Node root = new Node(10);
		root.add(root, 5);
		root.add(root, 15);
		System.out.println(root.search(root,10));
	}
}