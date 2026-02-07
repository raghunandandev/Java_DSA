package Graph.SCC;

import java.util.ArrayList;

public class TarjanBridge {
    public static void initGraph(ArrayList<Integer>[] graph ){
        for(int i=0;i<graph.length;i++){
            graph[i] = new ArrayList<>();
        }
    }
     public static void createGraph(ArrayList<Integer>[] graph,int u,int v){
        graph[u].add(v);
        graph[v].add(u);
    }
    public static void tarjanDFS(ArrayList<Integer>[] graph,int V,int[] dt,int[] low,int curr,int par,boolean[] visited,int time){
        visited[curr] = true;
        dt[curr] = low[curr] = ++time;

        System.out.println("curr : "+curr +" par : "+par+" time : "+time+ " dt[curr] :"+dt[curr]+" low[curr] : "+low[curr]);
        for(int i=0;i<graph[curr].size();i++){
            int nbr = graph[curr].get(i);

            // nbr == par continue
            if(nbr == par) continue;
            // nbr not visited
            else if(!visited[nbr]){
                tarjanDFS(graph, V, dt, low, nbr, curr, visited, time+1);
                low[curr] = Math.min(low[curr],low[nbr]);

                if(dt[curr] < low[nbr]){
                    System.out.println(curr +" <--Bridge--> " + nbr);
                }
            }
            else if(visited[nbr]){
                low[curr] = Math.min(low[curr],dt[nbr]);
            }
        }
    }
    public static void tarjansBridge(ArrayList<Integer>[] graph,int V){
        boolean visited[] = new boolean[V];
        int dt[] = new int[V];
        int low[] = new int[V];
        for(int i=0;i<V;i++){
            if(!visited[i]){
                System.out.println(i);
                tarjanDFS(graph,V,dt,low,i,-1,visited,0);
            }
        }
    }
    public static void tarjanAPDFS(ArrayList<Integer>[] graph,int V,int[] dt,int[] low,int curr,int par,boolean[] visited,int time,boolean[] ap){
        visited[curr] = true;
        dt[curr] = low[curr] = ++time;
        int children = 0;

        for(int i=0;i<graph[curr].size();i++){
            int nbr = graph[curr].get(i);

            if(nbr == par) continue;
            else if(visited[nbr]){
                low[curr] = Math.min(low[curr],dt[nbr]);
            }
            else if(!visited[nbr]){
                tarjanAPDFS(graph, V, dt, low, nbr, curr, visited, time,ap);

                low[curr] = Math.min(low[curr],low[nbr]);
                if(par != -1 && dt[curr] <= low[nbr]){
                    ap[curr] = true;
                    //System.out.println(curr+" is Articulation point");
                }
                children++;
            }
            
        }

        if(par == -1 && children > 1){
            ap[curr] = true;
            //System.out.println(curr+" is Articulation point");
        }
    }
    public static void tarjanArticulationPoint(ArrayList<Integer>[] graph,int V){
        boolean visited[] = new boolean[V];
        int dt[] = new int[V];
        int low[] = new int[V];
        int time = 0;
        boolean[] ap = new boolean[V];
        for(int i=0;i<graph.length;i++){
            if(!visited[i]){
                //System.out.println(i);
                tarjanAPDFS(graph,V,dt,low,i,-1,visited,time,ap);
            }
        }
        for(int i=0;i<V;i++){
            if(ap[i]){
                System.out.println("Articulation Point : "+i);
            }
        }
    }

    public static void main(String[] args) {
        final int V = 5;
        @SuppressWarnings("unchecked")
        ArrayList<Integer>[] graph = new ArrayList[V];
        initGraph(graph);

        createGraph(graph,0,1);
        createGraph(graph,0,2);
        createGraph(graph,0,3);
        createGraph(graph,1,2);
        createGraph(graph,3,4);
        //createGraph(graph,3,5);
        //createGraph(graph,4,5);

        tarjansBridge(graph,V);
        System.out.println();
        tarjanArticulationPoint(graph,V);

    }    
}
