package Day9;

public class WeightedGraph {
	 public static void main(String[] args) {
	    	int n = 5;
	    	int[][] edges = {{0,1,4},{0,2,2},{1,3,5},{2,3,1},{3,4,5}};
	    	int[][] graph = new int[n][n];
	    	for(int[]e:edges) {
	    		graph[e[0]][e[1]] = e[2];
	    		graph[e[1]][e[0]] = e[2];
	    	}
	    	for(int i=0;i<n;i++) {
	    		for(int j=0;j<n;j++) {
	    			System.out.print(graph[i][j]+" ");
	    		}
	    		System.out.println();
	    	}
	    }
}
