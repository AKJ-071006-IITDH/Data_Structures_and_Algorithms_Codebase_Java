// Undirected : DFS, BFS, DSU
// Directed : DFS, BFS, Topological Sort
// Why DFS and not BFS for finding cycle in graphs?
import java.util.*;
public class Cycle_Detection_UD_dfs
{
    public static class Edge
    {
        int src;
        int dest;
        int wt;
        public Edge(int src, int dest, int wt)
        {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    public boolean detect_Cycle_util(ArrayList<ArrayList<Edge>> graph, boolean visited[], int src, int parent) // Modified DFS
    {
        visited[src] = true;
        for(int i=0;i< graph.get(src).size();i++)
        {
            Edge edge = graph.get(src).get(i);
            // 1. If it is NOT visited, go explore it
            if(!visited[edge.dest]) 
            {
                if(detect_Cycle_util(graph, visited, edge.dest, src)) 
                {
                    return true;
                }
            } 
            // 2. If it WAS already visited, and it is NOT the parent we just came from, it's a cycle!
            else if(visited[edge.dest] && parent != edge.dest) 
            {
                return true;
            }
        }
        return false;
    }

    public boolean doesCycleExists(ArrayList<ArrayList<Edge>> graph, boolean visited[]) 
    {
        for(int i=0;i <graph.size();i++)
        {
            if(!visited[i])
            {
                if(detect_Cycle_util(graph, visited, i,-1))
                {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String args[])
    {
        Cycle_Detection_UD_dfs cdud = new Cycle_Detection_UD_dfs();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of vertices: ");
        int v = sc.nextInt();
        System.out.print("Enter the number of edges: ");
        int e = sc.nextInt();

        ArrayList<ArrayList<Edge>> graph = new ArrayList<>();

        for(int i=0; i<v; i++)
        {
            graph.add(new ArrayList<Edge>());
        }

        System.out.println("Now enter all the edges of the graph in the format (src, dest, wt):");
        for(int i=0; i<e; i++)
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int wt = sc.nextInt();

            // Undirected graph
            graph.get(src).add(new Edge(src,dest,wt));
            graph.get(dest).add(new Edge(dest, src, wt));

        }
        sc.close();

        boolean visited[] = new boolean[v];
        for(int i=0; i<v; i++)
        {
            visited[i] = false;
        }

        if(cdud.doesCycleExists(graph, visited))
        {
            System.out.println("Cycle Exists.");
        }
        else
        {
            System.out.println("Cycle does not Exist");
        }
    }
}
