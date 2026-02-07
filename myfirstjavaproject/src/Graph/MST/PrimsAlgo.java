package Graph.MST;
import java.util.*;
public class PrimsAlgo {
    static class Edge{
        int src,dest,wt;

        public Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
        
    }
    static class Pair implements Comparable<Pair>{
        int vertex,cost;

        public Pair(int vertex, int cost) {
            this.vertex = vertex;
            this.cost = cost;
        }
        @Override
        public int compareTo(Pair that){
            return this.cost - that.cost;
        }
    }
    public static void primsAlgo(ArrayList<Edge>[] graph){
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        int finalCost = 0;
        boolean visited[] = new boolean[graph.length];
        pq.add(new Pair(0, 0));
        while(!pq.isEmpty()){
            Pair curr = pq.remove();

            if(!visited[curr.vertex]){
                visited[curr.vertex] = true;
                finalCost += curr.cost;

                for(int j=0;j<graph[curr.vertex].size();j++){
                    Edge e = graph[curr.vertex].get(j);
                    pq.add(new Pair(e.dest, e.wt));
                }
            }
        }
        System.out.println("Final Cost is : "+finalCost);
    }
    
    public static void main(String[] args) {
        int v = 4;
        
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[v];

        for(int i=0;i<v;i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0,1,10));
        graph[0].add(new Edge(0,2,15));
        graph[0].add(new Edge(0,3,30));

        graph[1].add(new Edge(1,0,10));
        graph[1].add(new Edge(1,3,40));

        graph[2].add(new Edge(2,0,15));
        graph[2].add(new Edge(2,3,50));

        graph[3].add(new Edge(3,0,30));
        graph[3].add(new Edge(3,1,40));
        graph[3].add(new Edge(3,2,50));

        primsAlgo(graph);
    }
}
