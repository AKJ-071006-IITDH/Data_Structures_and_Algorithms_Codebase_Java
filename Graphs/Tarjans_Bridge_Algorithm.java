import java.util.*;

public class Tarjans_Bridge_Algorithm 
{
    public static class Edge 
    {
        int src;
        int dest;

        public Edge(int src, int dest) 
        {
            this.src = src;
            this.dest = dest;
        }
    }

    // A global timer to keep track of Discovery Times
    int time = 0;

    public void dfs(ArrayList<ArrayList<Edge>> graph, int curr, int parent, int dt[], int low[], boolean visited[]) 
    {
        visited[curr] = true;
        
        // 1. When we first arrive, both times are the current tick of the clock
        time++;
        dt[curr] = time;
        low[curr] = time;

        // 2. Look at all neighbors
        for(int i = 0; i < graph.get(curr).size(); i++) 
        {
            Edge e = graph.get(curr).get(i);
            int neighbor = e.dest;

            // RULE A: Don't just walk immediately back to the node that called us!
            if(neighbor == parent) 
            {
                continue;
            } 
            // RULE B: We found an unvisited neighbor. Go explore it!
            else if(!visited[neighbor]) 
            {
                dfs(graph, neighbor, curr, dt, low, visited);

                // When the DFS comes back, check if the neighbor found a better escape route
                low[curr] = Math.min(low[curr], low[neighbor]);

                // THE BRIDGE CONDITION: 
                // Did the neighbor fail to find an escape route older than me?
                if(low[neighbor] > dt[curr]) 
                {
                    System.out.println("CRITICAL BRIDGE FOUND: " + curr + " --- " + neighbor);
                }
            } 
            // RULE C: We hit a city we ALREADY visited (A Back-Edge!)
            // This is our escape route. Update our lowest time!
            else 
            {
                low[curr] = Math.min(low[curr], dt[neighbor]);
            }
        }
    }

    public void getBridges(ArrayList<ArrayList<Edge>> graph, int V) 
    {
        int dt[] = new int[V];
        int low[] = new int[V];
        boolean visited[] = new boolean[V];

        // We run a loop just in case the graph has disconnected islands (a Forest)
        for(int i = 0; i < V; i++) 
        {
            if(!visited[i]) 
            {
                // The starting node has no parent, so we pass -1
                dfs(graph, i, -1, dt, low, visited);
            }
        }
    }

    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of vertices: ");
        int V = sc.nextInt();
        System.out.print("Enter number of edges: ");
        int E = sc.nextInt();

        ArrayList<ArrayList<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++) 
        {
            graph.add(new ArrayList<Edge>());
        }

        System.out.println("Enter edges (src, dest):");
        for (int i = 0; i < E; i++) 
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            
            // Undirected Graph!
            graph.get(src).add(new Edge(src, dest));
            graph.get(dest).add(new Edge(dest, src));
        }
        sc.close();

        Tarjans_Bridge_Algorithm tba = new Tarjans_Bridge_Algorithm();
        tba.getBridges(graph, V);
    }
}