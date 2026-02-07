import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class AdjacencyList {
    static class Edge{
        int src;
        int dest;
        int wt;
        public Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    public static void printGraph(ArrayList<Edge>[] graph){
        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].size();j++){
                Edge e = graph[i].get(j);
                System.out.println(e.src+", "+e.dest+", "+e.wt);
            }
        }
    }
    public static void bfs(ArrayList<Edge>[] graph,int curr,boolean visited[]){
        Queue<Integer> q = new LinkedList<>();
        //boolean visited[] = new boolean[graph.length];

        q.add(curr);
        
        //visited[0] = true;
        while(!q.isEmpty()){
            int node = q.remove();
            //System.out.println("node : "+node +"qpeek"+q.peek());
            
            if(!visited[node]){ //not visited
                visited[node] = true;
                System.out.println(node);
                for(int i=0;i<graph[node].size();i++){
                    Edge e = graph[node].get(i);
                    q.add(e.dest);
                    // System.out.println("edge : "+e.dest);
                }
            }
        }
    }
    public static void dfs(ArrayList<Edge>[] graph,int currNode,boolean visited[]){
        System.out.println(currNode);
        visited[currNode] = true;

        for(int i=0;i<graph[currNode].size();i++){
            Edge e = graph[currNode].get(i);
            if(!visited[e.dest]) dfs(graph,e.dest,visited);
        }
    }
    public static boolean hasPath(ArrayList<Edge>[] graph,int src,int dest,boolean visited[]){
        if(src == dest){
            return true;
        }
        visited[src] = true;
        for(int i=0;i<graph[src].size();i++){
            Edge e = graph[src].get(i);
            if(!visited[e.dest] && hasPath(graph, e.dest, dest, visited)){
                return true;
            }
        }
        return false;
    }
    public static boolean detectCycle(ArrayList<Edge>[] graph,int curr,int par,boolean visited[]){
        visited[curr] = true;

        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);

            //case 3 neighbour not visited
            if(!visited[e.dest]){
                if(detectCycle(graph, e.dest, curr, visited)){
                    return true;
                }
            }else if(visited[e.dest] && e.dest != par){//case 1:neighbour visted but not parent
                return true;
            }
            //case 3 neighbour visited & parent
            //continue
        }
        return false;
    }
    public static void cycleDetection(ArrayList<Edge>[] graph){
        int i=0;
        boolean visitedDetectCycle[] = new boolean[graph.length];
        for(;i<graph.length;i++){
            if(!visitedDetectCycle[i]){
                boolean isCycle = detectCycle(graph,i,-1,visitedDetectCycle);
                if(isCycle){
                    System.out.println("cycle detected in graph");
                    break;
                }
            }
        }
        if(i == graph.length) System.out.println("cycle not detected");
    }
    public static boolean isBipartiteGraph(ArrayList<Edge>[] graph){
        int color[] = new int[graph.length];
        Arrays.fill(color,-1);

        Queue<Integer> q = new LinkedList<>();
        
        for(int i=0;i<graph.length;i++){
            if(color[i] == -1){
                q.add(i);
                color[i] = 0;
                while(!q.isEmpty()){
                    int curr = q.remove();
                    for(int j=0;j<graph[curr].size();j++){
                        Edge e = graph[curr].get(j);
                        int neighbour = e.dest;
                        if(color[neighbour] == -1){
                            color[neighbour] = color[curr] == 0?1:0;
                            q.add(neighbour);
                        }else if(color[curr] == color[neighbour]){
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
    public static void bipartiteGraph(ArrayList<Edge>[] graph){
        
        boolean result = isBipartiteGraph(graph);
        System.out.println(result);
    }
    public static void main(String args[]){
        int v = 11;
                
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[v];
        
        for(int i=0;i<v;i++){
            graph[i] = new ArrayList<>();
        }

        //for vertex 0
        graph[0].add(new Edge(0, 1,5));

        //for vertex 1
        graph[1].add(new Edge(1,0,5));
        graph[1].add(new Edge(1,2,1));
        graph[1].add(new Edge(1,3,3));

        //for vertex 2
        graph[2].add(new Edge(2,1,1));
        graph[2].add(new Edge(2,3,1));
        graph[2].add(new Edge(2,4,2));

        //for vertex 3
        graph[3].add(new Edge(3,1,3));
        graph[3].add(new Edge(3,2,1));
        
        //for vertex 4
        graph[4].add(new Edge(4,2,2));

        //for vertex 5
        graph[5].add(new Edge(5,6,2));
        graph[5].add(new Edge(5, 7, 3));

        //for vertex 6
        graph[6].add(new Edge(6,5,2));
        graph[6].add(new Edge(6,7,4));

        //for vertex 7
        graph[7].add(new Edge(7,5,3));
        graph[7].add(new Edge(7,6,4));

        //for vertex 8
        graph[8].add(new Edge(8,9,1));

        //for vertex 9
        graph[9].add(new Edge(9,8,1));

        //for vertex 10
        graph[10].add(new Edge(10,10,0));

        //printGraph(graph);
        //breadth first search for the graph
        // boolean visitedBFS[] = new boolean[graph.length];
        // for(int i=0;i<graph.length;i++){
        //     if(!visitedBFS[i]){
        //         bfs(graph,i,visitedBFS);
        //     }
        // }
        //bfs(graph);

        //depth first search for the graph
        // boolean visitedDFS[] = new boolean[graph.length];
        // for(int i=0;i<graph.length;i++){
        //     if(!visitedDFS[i]){
        //         dfs(graph,i,visitedDFS);
        //     }
        // }
        //dfs(graph,0,new boolean[graph.length]);

        //implementing has path function
        // boolean path = hasPath(graph,5,7,new boolean[v]);
        // System.out.println(path);

        //detecting cycle in a graph
        //cycleDetection(graph);

        //is graph bipartite
        bipartiteGraph(graph);
    }
}
