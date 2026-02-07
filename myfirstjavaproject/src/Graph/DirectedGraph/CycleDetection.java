package DirectedGraph;

import java.util.ArrayList;
import java.util.Queue;
import java.util.Stack;
import java.util.LinkedList;


class CycleDetection {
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
    public static boolean detectCycleUtil(ArrayList<Edge>[] graph,int curr,boolean[] visited,boolean[] stack){
        visited[curr] = true;
        stack[curr] = true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            int neighbour = e.dest;
            if(stack[neighbour]){
                return true;
            }else if(!visited[neighbour]){
                if(detectCycleUtil(graph, neighbour, visited, stack)){
                    return true;
                }
            }
        }
        stack[curr] = false;
        return false;
    }
    public static void detectCycle(ArrayList<Edge>[] graph){
        boolean visited[] = new boolean[graph.length];
        boolean stack[] = new boolean[graph.length];
        int i=0;
        for(;i<graph.length;i++){
            if(!visited[i]){
                if(detectCycleUtil(graph,0,visited,stack)){
                    System.out.println("Cycle Detected");
                    break;
                }
            }
        }
        if(i == graph.length){
            System.out.println("cycle not detected");
        }
    }
    public static void topologicalSortingUtil(ArrayList<Edge>[] graph,int curr,boolean visited[],Stack<Integer> stack){
        visited[curr] = true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e = graph[curr].get(i);
            if(!visited[e.dest]){
                topologicalSortingUtil(graph, e.dest, visited, stack);
            }
        }
        stack.push(curr);
    }
    public static void topologicalSorting(ArrayList<Edge>[] graph){
        boolean visited[] = new boolean[graph.length];
        Stack<Integer> stack = new Stack<>();

        for(int i=0;i<graph.length;i++){
            if(!visited[i]){
                topologicalSortingUtil(graph,0,visited,stack);
            }
        }
        while(!stack.isEmpty()){
            System.out.println(stack.pop());
        }
    }
    public static void calcIndeg(ArrayList<Edge>[] graph,int indeg[]){
        for(int i=0;i<graph.length;i++){
            int curr = i;
            for(int j=0;j<graph[curr].size();i++){
                Edge e = graph[curr].get(j);
                indeg[e.dest]++;
            }
        }
    }
    
    public static void topoKahns(ArrayList<Edge>[] graph){
        int indeg[] = new int[graph.length];
        calcIndeg(graph,indeg);
        Queue<Integer> q = new LinkedList<>();

        for(int i=0;i<indeg.length;i++){
            if(indeg[i] == 0){
                q.offer(i);
            }
        }
        while(!q.isEmpty()){
            int curr = q.poll();
            System.out.println(curr);

            for(int i=0;i<graph[curr].size();i++){
                Edge e = graph[curr].get(i);
                indeg[e.dest]--;
                if(indeg[e.dest] == 0){
                    q.offer(e.dest);
                }
            }
        }
    }
    public static void findAllPath(ArrayList<Edge>[] graph,int src,int dest,String path){
        if(src == dest){
            path += dest;
            System.out.println(path);
            return;
        }
        for(int i=0;i<graph[src].size();i++){
            Edge e = graph[src].get(i);
            findAllPath(graph, e.dest, dest, path+src);
        }
    }
    public static void main(String args[]){
        int v = 4;
        // array of ArrayList
        ArrayList<Edge>[] graph = new ArrayList[v];
        
        for(int i=0;i<v;i++){
            graph[i] = new ArrayList<>();
        }

        //cretating a graph
        graph[0].add(new Edge(0,1,2));
        graph[0].add(new Edge(0,2,1));
        graph[1].add(new Edge(1,3,3));
        graph[3].add(new Edge(3,2,2));
        
        //cycle detection------------------------------------
        //detectCycle(graph);

        //topological sorting---------------------------------
        //topologicalSorting(graph);

        //topological sorting using Kahn's algorithm
        // System.out.println("topological sorting using Kahn's algorithm");
        // topoKahns(graph);
        // System.out.println("done");

        //All Path from source to target-----------------------
        findAllPath(graph,0,2,"");
    }
    
}