import java.util.*;
public class Edmonds_Karp_Algorithm
{
    // Step 1: The BFS to find an available path from Source and Sink
    public boolean bfs(int residualGraph[][], int source, int sink, int parent[])
    {
        boolean visited[] = new boolean[residualGraph.length];
        Queue<Integer> queue = new LinkedList<>();

        queue.add(source);
        visited[source] = true;
        parent[source] = -1;

        while(!queue.isEmpty())
        {
            int u = queue.remove();
            for(int i=0; i<residualGraph.length; i++)
            {
                if(!visited[i] && residualGraph[u][i] > 0)
                {
                    if(i == sink)
                    {
                        parent[i] = u;
                        return true;
                    }
                    queue.add(i);
                    parent[i] = u;
                    visited[i] = true;
                }
            }
        }
        return false;   // The sink is totally blocked off, No more paths exist.
    }

    // Step 2: The Core Edmond-Karp Logic
    public void edmondsKarp(int graph[][], int source, int sink)
    {
        int residualGraph[][] = new int[graph.length][graph.length];
        
        for(int i=0; i< graph.length; i++)
        {
            for(int j=0; j<graph.length; j++)
            {
                residualGraph[i][j] = graph[i][j];
            }
        }

        int parent[] = new int[graph.length];   // Array filled by bfs to remember the exact path it takes
        int maxFlow = 0;

        // Step 3: Keep pumping water as long as BFS can find a valid path
        while(bfs(residualGraph, source, sink, parent))
        {
            // Find the thinest pipe on the path , BFS found
            int pathFlow = Integer.MAX_VALUE;

            for(int v = sink; v != source; v = parent[v])
            {
                int u = parent[v];
                pathFlow = Math.min(pathFlow, residualGraph[u][v]);
            }

            // Step 4: Update the capacities in the residual graph

            for(int v = sink; v != source; v= parent[v])
            {
                int u = parent[v];

                // The forward pipe loses capacity (filled with water)
                residualGraph[u][v] -= pathFlow;

                // The backward "phantom" pipe gains capacity (the Undo button)
                residualGraph[v][u] += pathFlow;
            }

            maxFlow += pathFlow;
            System.out.println("BFS found a path! Pushed "+ pathFlow + " units of water. ");
        }
        System.out.println("\nAbsolute Maximum Network Flow: " + maxFlow);
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of vertices: ");
        int v = sc.nextInt();
        System.out.print("Enter the number of edges: ");
        int e = sc.nextInt();

        int graph[][] = new int[v][v];

        System.out.println("Enter the edges (src, dest, capacity): ");
        for(int i=0; i<e; i++)
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int capacity = sc.nextInt();

            graph[src][dest] = capacity;
        }

        System.out.print("Enter the Source Vertex (S): ");
        int source = sc.nextInt();
        System.out.print("Enter the Sink Vertex (T): ");
        int sink = sc.nextInt();
        sc.close();

        Edmonds_Karp_Algorithm eka = new Edmonds_Karp_Algorithm();
        eka.edmondsKarp(graph, source, sink);
    }
}
