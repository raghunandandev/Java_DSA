package BellmanFordAlgo;
import java.util.*;
public class BellmanFord {
    static class Edge{
        int src,dest,wt;

        public Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
        
    }
    public static void bellmanFord(ArrayList<Edge>[] graph,int n){
        int dist[] = new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[0] = 0;

        for(int i=0; i < n-1 ;i++){
            for(int j=0; j < n ;j++){
                for(int k=0;k<graph[j].size();k++){
                    Edge e = graph[j].get(k);
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;

                    if(dist[u] != Integer.MAX_VALUE && dist[u]+wt < dist[v]){
                        dist[v] = dist[u] + wt;
                    }
                }
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(dist[i]+" ");
        }
        System.out.println();
    }
    public static void bellmanFord2(ArrayList<Edge> edges,int n){
        int dist[] = new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[0] = 0;

        for(int i=0;i<n;i++){
            for(int j=0;j<edges.size();j++){
                Edge e = edges.get(j);
                int u = e.src;
                int v = e.dest;
                int wt = e.wt;

                if(dist[u] != Integer.MAX_VALUE && dist[u]+wt < dist[v]){
                    dist[v] = dist[u] + wt;
                }
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(dist[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int v = 5;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[v];
        for(int i=0;i<v;i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0,1,2));
        graph[0].add(new Edge(0,2,4));
        graph[1].add(new Edge(1,2,-4));
        graph[2].add(new Edge(2,3,2));
        graph[3].add(new Edge(3,4,4));
        graph[4].add(new Edge(4,1,-1));

        bellmanFord(graph,v);

        // bellmanFord another method
        ArrayList<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0,1,2));
        edges.add(new Edge(0,2,4));
        edges.add(new Edge(1,2,-4));
        edges.add(new Edge(2,3,2));
        edges.add(new Edge(3,4,4));
        edges.add(new Edge(4,1,-1));
        bellmanFord2(edges,5);
    }
}
