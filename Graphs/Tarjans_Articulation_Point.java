import java.util.*;

public class Tarjans_Articulation_Point 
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

    int time = 0;

    public void dfs(ArrayList<ArrayList<Edge>> graph, int curr, int parent, int dt[], int low[], boolean visited[], boolean isAP[]) 
    {
        visited[curr] = true;
        time++;
        dt[curr] = time;
        low[curr] = time;
        
        int children = 0; // Track independent DFS branches for the Root node

        for(int i = 0; i < graph.get(curr).size(); i++) 
        {
            Edge e = graph.get(curr).get(i);
            int neighbor = e.dest;

            if(neighbor == parent) 
            {
                continue;
            } 
            else if(!visited[neighbor]) 
            {
                children++; // We found a new independent branch!
                dfs(graph, neighbor, curr, dt, low, visited, isAP);

                low[curr] = Math.min(low[curr], low[neighbor]);

                // RULE 1: Standard Articulation Point Check (Notice the >= )
                if(parent != -1 && low[neighbor] >= dt[curr]) 
                {
                    isAP[curr] = true;
                }
            } 
            else 
            {
                // A Back-Edge! Update escape route.
                low[curr] = Math.min(low[curr], dt[neighbor]);
            }
        }

        // RULE 2: The Root Node Special Check
        if(parent == -1 && children > 1) 
        {
            isAP[curr] = true;
        }
    }

    public void getArticulationPoints(ArrayList<ArrayList<Edge>> graph, int V) 
    {
        int dt[] = new int[V];
        int low[] = new int[V];
        boolean visited[] = new boolean[V];
        boolean isAP[] = new boolean[V]; // Tracks the final answers

        for(int i = 0; i < V; i++) 
        {
            if(!visited[i]) 
            {
                dfs(graph, i, -1, dt, low, visited, isAP);
            }
        }

        // Print the results safely without duplicates
        System.out.println("Critical Articulation Points (Single Points of Failure):");
        for(int i = 0; i < V; i++) 
        {
            if(isAP[i]) 
            {
                System.out.println("Node " + i);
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
        for(int i = 0; i < V; i++) 
        {
            graph.add(new ArrayList<Edge>());
        }

        System.out.println("Enter edges (src, dest):");
        for(int i = 0; i < E; i++) 
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            
            graph.get(src).add(new Edge(src, dest));
            graph.get(dest).add(new Edge(dest, src));
        }
        sc.close();

        Tarjans_Articulation_Point tap = new Tarjans_Articulation_Point();
        tap.getArticulationPoints(graph, V);
    }
}