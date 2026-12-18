package Day9;
import java.util.*;
public class DirectedGraphEdges {
	 public static void main(String[] args) {
	    	int n = 5;
	    	int[][] edges = {{0,1},{0,2},{1,3},{2,4}};
	    	int[][] graph = new int[n][n];
	    	for(int[]e:edges) {
	    		graph[e[0]][e[1]] = 1;
	    	}
	    	System.out.println(Arrays.deepToString(graph));
	    	System.out.println();
	    	
	    }
}
