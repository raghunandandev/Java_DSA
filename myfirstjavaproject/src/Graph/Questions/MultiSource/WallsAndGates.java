package Graph.Questions.MultiSource;

import java.util.ArrayList;
import java.util.List;

public class WallsAndGates {
    static int dirs[][] = {
        {0,1}, {1, 0}, {0, -1}, {-1, 0}
    };
    public static void dfs(int graph[][], int i, int j,int m, int n, boolean[][] visited) {
        visited[i][j] = true;

        for(int dir[] : dirs){
            int ni = i + dir[0];
            int nj = j + dir[1];

            if(ni >= 0 && nj >= 0 && ni < m && nj < n && !visited[ni][nj] && graph[ni][nj] != -1 && graph[ni][nj] != 0){
                
                graph[ni][nj]= Math.min(graph[ni][nj], graph[i][j] + 1);
                dfs(graph, ni, nj, m, n, visited);
            }
        }
    }
    public static void main(String[] args) {
        int inf = Integer.MAX_VALUE;
        int[][] graph = {
            {inf, -1, 0, inf},
            {inf, inf, inf, -1},
            {inf, -1, inf, -1},
            {0, -1, inf, inf}
        };
        int m = graph.length;
        int n = graph[0].length;

        //List<Integer> gates = new ArrayList<>();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(graph[i][j] == 0) {
                    //list.add(i * n + j);
                    boolean visited[][] = new boolean[m][n];
                    dfs(graph, i, j, m, n, visited);
                }
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                
                    // list.add(i * n + j);
                    System.out.print(graph[i][j] + "  ");
                
            }
            System.out.println();

        }

    }
}
