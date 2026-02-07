package DijkstrasAlgo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class Dijkstras {
    static class Edge{
        int src,dest,wt;

        public Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }   
    }
    static class Pair implements Comparable<Pair>{
        int node;
        int dist;
        public Pair(int node, int dist) {
            this.node = node;
            this.dist = dist;
        }
        @Override
        public int compareTo(Pair that){
            return this.dist - that.dist;
        }

    }
    public static void dijkstraAlgo(ArrayList<Edge>[] graph,int src){
        int d[] = new int[graph.length];
        Arrays.fill(d,Integer.MAX_VALUE);
        d[src] = 0;

        boolean visited[] = new boolean[graph.length];

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        pq.add(new Pair(src, 0));

        while(!pq.isEmpty()){
            Pair curr = pq.remove();

            if(!visited[curr.node]){
                visited[curr.node] = true;
                for(int i=0;i<graph[curr.node].size();i++){
                    Edge e = graph[curr.node].get(i);
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;
                    if(d[u] + wt < d[v]){
                        d[v] = d[u] + wt;
                        pq.add(new Pair(v, d[v]));
                    }
                }
            }
        }
        for(int i=0;i<d.length;i++){
            System.out.println(i+"-> "+d[i]);
        }
    }
    public static void main(String[] args) {
        int v = 8;
        
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[v];
        for(int i=0;i<v;i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0,1,1));
        graph[0].add(new Edge(0,2,2));
        
        graph[1].add(new Edge(1,3,2));
        graph[1].add(new Edge(1,7,7));
        graph[1].add(new Edge(1,0,1));

        graph[2].add(new Edge(2,0,2));
        graph[2].add(new Edge(2,3,2));
        graph[2].add(new Edge(2,5,5));

        graph[3].add(new Edge(3,1,2));
        graph[3].add(new Edge(3,2,2));
        graph[3].add(new Edge(3,4,6));

        graph[4].add(new Edge(4,3,6));
        graph[4].add(new Edge(4,7,3));
        graph[4].add(new Edge(4,5,2));

        graph[5].add(new Edge(5,2,5));
        graph[5].add(new Edge(5,4,2));
        graph[5].add(new Edge(5,6,1));

        graph[6].add(new Edge(6,5,1));
        graph[6].add(new Edge(6,7,1));

        graph[7].add(new Edge(7,1,7));
        graph[7].add(new Edge(7,4,3));
        graph[7].add(new Edge(7,6,1));



        dijkstraAlgo(graph,0);
    }
}
