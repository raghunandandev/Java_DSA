package Graph.DijkstrasAlgo;

import java.util.*;

public class shortestPath {
    static class Edge implements Comparable<Edge>{
        int src,dest,wt;
        
        public Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }

        @Override
        public int compareTo(Edge that){
            return this.src - that.src;
        }
    }

    static class Pair implements Comparable<Pair>{

        int node,cost;

        public Pair(int node, int cost) {
            this.node = node;
            this.cost = cost;
        }

        @Override
        public int compareTo(Pair o) {
            return this.cost - o.cost;
        }
        
        
    }

    public static void createGraph(ArrayList<Edge>[] graph,int u,int v,int w){
        graph[u].add(new Edge(u,v,w));
        graph[v].add(new Edge(v,u,w));
    }
    public static void dijkstra(ArrayList<Edge>[] graph,int source,int dest){
        int dist[] = new int[graph.length];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[source] = 0;
        boolean vis[] = new boolean[graph.length];

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.offer(new Pair(source, 0));
        while(!pq.isEmpty()){
            Pair curr = pq.poll();

            if(!vis[curr.node]){
                vis[curr.node] = true;

                for(int i=0;i<graph[curr.node].size();i++){
                    Edge e = graph[curr.node].get(i);

                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;

                    if(dist[u] + wt < dist[v]){
                        dist[v] = dist[u] + wt;
                        pq.add(new Pair(v, dist[v]));
                    }
                }
            }

        }

        System.out.println(dist[dest]);
    }
    public static void bfs(ArrayList<Edge>[] graph,int source){
        boolean visited[] = new boolean[graph.length];
        int order[] = new int[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!visited[i]){
                bfsUtil(graph, i,visited,order);
            }
        }

        int s = order[0];
        int d = order[graph.length - 1];
        System.out.println(s+" "+d);

        dijkstra(graph,s,d);
        
    }
    public static void bfsUtil(ArrayList<Edge>[] graph,int source,boolean[] vis,int[] order){
        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        //boolean[] vis = new boolean[graph.length];

        while(!q.isEmpty()){
            int curr = q.poll();
            //System.out.print(curr+" ");
            if(!vis[curr]){
                vis[curr] = true;
                System.out.print(curr+" ");

                order[curr] = curr;
                for(int i=0;i<graph[curr].size();i++){
                    Edge e = graph[curr].get(i);
                    
                        q.offer(e.dest);
                    
                }
            }    
        }
    }
    public static void main(String[] args) {
        int n,m;
        Scanner sc = new Scanner(System.in);
        
        n = sc.nextInt();
        m = sc.nextInt();

        ArrayList<Edge>[] graph = new ArrayList[n];
        for(int i=0;i<n;i++){
            graph[i] = new ArrayList<>();
        }

        // for(int i=0;i<m;i++){
        //     int u = sc.nextInt();
        //     int v = sc.nextInt();
        //     int w = sc.nextInt();

        //     createGraph(graph,u,v,w);
        // }
        createGraph(graph, 0,1,1);
        createGraph(graph, 0,2,4);
        createGraph(graph, 1,2,2);
        createGraph(graph, 1,3,5);
        createGraph(graph, 2,3,1);
        System.out.println("graph formed");
        int source = sc.nextInt();

        // for(int i=0;i<n;i++){
        //     for(int j=0;j<graph[i].size();j++){
        //         Edge e = graph[i].get(j);
        //         System.out.println(e.src+" "+e.dest+" "+e.wt);
        //     }
        // }
        
        bfs(graph,source);


    }
}
