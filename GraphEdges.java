package Day9;

public class GraphEdges {
    public static void main(String[] args) {
    	int n = 5;
    	int[][] edges = {{0,1},{0,2},{1,3},{2,4}};
    	int[][] graph = new int[n][n];
    	for(int[]e:edges) {
    		graph[e[0]][e[1]] = 1;
    		graph[e[1]][e[0]] = 1;
    	}
    	for(int i=0;i<n;i++) {
    		for(int j=0;j<n;j++) {
    			System.out.print(graph[i][j]+" ");
    		}
    		System.out.println();
    	}
    }
}
