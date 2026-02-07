package Graph.SCC;

import java.util.ArrayList;
import java.util.Stack;

public class KosarajuAlgo {
    static class Edge{
        int src,dest,wt;

        public Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
        
    }
    public static void createGraph(ArrayList<Integer>[] graph,int u,int v){
        graph[u].add(v);

    }
    public static void topSort(ArrayList<Integer>[] graph,int V,int curr,boolean[] visited,Stack<Integer> stack){
        visited[curr] = true;
        for(int i=0;i<graph[curr].size();i++){
            int nbr = graph[curr].get(i);
            if(!visited[nbr]){
                topSort(graph, V, nbr, visited, stack);
            }  
        }
        stack.push(curr);
    }
    public static void transposeGraph(ArrayList<Integer>[] graph,ArrayList<Integer>[] transpose,int V){
        for(int u=0;u<V;u++){
            for(int v : graph[u]){
                transpose[v].add(u);
            }
        }
    }
    public static void initGraph(ArrayList<Integer>[] graph ){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }
    }
    public static void bfs(ArrayList<Integer>[] graph,int curr,boolean[] visited ){
        visited[curr] = true;
        System.out.print(curr+" ");
        for(int i=0;i<graph[curr].size();i++){
            int nbr = graph[curr].get(i);
            if(!visited[nbr]){
                bfs(graph,nbr , visited);
            }
        }
        //System.out.println();
    }

    public static void kosarajuSCC(ArrayList<Integer>[] graph,int V){
        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        for(int i=0;i<graph.length;i++){
            if(!visited[i]){
                topSort(graph,V,i,visited,stack);
            }
        }
        
        @SuppressWarnings("unchecked")
        ArrayList<Integer>[] transpose = new ArrayList[V];
        initGraph(transpose);
        transposeGraph(graph,transpose,V);

        visited = new boolean[V];
        while(!stack.isEmpty()){
            int curr = stack.pop();
            if(!visited[curr]){
                System.out.print("SCC -> ");
                bfs(transpose,curr,visited);
                System.out.println();
            }
        }

    }
    public static void main(String[] args) {
        final int V = 5;
        @SuppressWarnings("unchecked")
        ArrayList<Integer>[] graph = new ArrayList[V];
        initGraph(graph);

        createGraph(graph,0,2);
        createGraph(graph,0,3);
        createGraph(graph,1,0);
        createGraph(graph,2,1);
        createGraph(graph,3,4);

        kosarajuSCC(graph,V);

    }
}
