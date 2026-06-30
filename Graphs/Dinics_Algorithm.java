import java.util.*;
public class Dinics_Algorithm
{
    // Step 1: BFS creates the Level Graph (Waterfall)
    public boolean bfs(int residualGraph[][], int level[], int source, int sink)
    {
        for(int i=0; i< residualGraph.length; i++)
        {
            level[i] = -1;
        }

        Queue<Integer> queue = new LinkedList<>();
        level[source] = 0;
        queue.add(source);

        while(!queue.isEmpty())
        {
            int u = queue.remove();

            for(int i=0; i< residualGraph.length; i++)
            {
                if(level[i] <0 && residualGraph[u][i] > 0)
                {
                    level[i] = level[u] + 1;    // assign the next downfall
                    queue.add(i);
                }
            }
        }
        // If the sink has a level > 0, it means it is reachable
        return level[sink] >= 0;
    }

    // Step 2: DFS floods the waterfall
    public int dfs(int residualGraph[][], int level[], int ptr[], int curr, int sink, int flow)
    {
        if(curr == sink)
        {
            return flow;// Reached the ocean, Return the vol of water we mamnged to carry
        }

        // ptr[u] remembers the last pipe we checked/ prevents us from checking dead ends twice
        for(; ptr[curr] < residualGraph.length; ptr[curr]++)
        {
            int v = ptr[curr];

            // Water can only flow strictly downlevel AND if the pipe has space
            if(level[v] == level[curr]+1 && residualGraph[curr][v] > 0)
            {
                // Find the minimum capacity of this current route
                int bottleneck = Math.min(flow, residualGraph[curr][v]);

                // Recursively push water forward
                int pushedWater = dfs(residualGraph, level, ptr, v, sink, bottleneck);

                if(pushedWater > 0)
                {
                    // Update the residual graph
                    residualGraph[curr][v] -= pushedWater;  // Forward pipe loses space
                    residualGraph[v][curr] += pushedWater;   // Phantom backward pipe gains space

                    return pushedWater;
                }

            }
        }

        return 0;   // Complete dead end
    }

    public void dinicMaxFlow(int graph[][], int source, int sink, int V) 
    {
        int residualGraph[][] = new int[V][V];
        for (int i = 0; i < V; i++) 
        {
            for (int j = 0; j < V; j++) 
            {
                residualGraph[i][j] = graph[i][j];
            }
        }

        int level[] = new int[V];
        int maxFlow = 0;

        // While BFS can still build a valid waterfall to the sink...
        while(bfs(residualGraph, level, source, sink)) 
        {
            // The pointer array tracks dead-ends for the DFS. 
            // We reset it to 0 for every new BFS waterfall.
            int ptr[] = new int[V]; 
            
            // Unleash the DFS! Keep pushing water until no more can get through this level graph.
            while(true) 
            {
                int pushed = dfs(residualGraph, level, ptr, source, sink, Integer.MAX_VALUE);
                if(pushed == 0) 
                {
                    break; // No more water can reach the sink in this phase
                }
                maxFlow += pushed;
                System.out.println("DFS flooded a path! Pushed " + pushed + " units.");
            }
        }

        System.out.println("\nAbsolute Maximum Network Flow: " + maxFlow);
    }

    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int V = sc.nextInt();
        System.out.print("Enter number of edges: ");
        int E = sc.nextInt();

        int graph[][] = new int[V][V];

        System.out.println("Enter edges (src, dest, capacity):");
        for (int i = 0; i < E; i++) 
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

        Dinics_Algorithm da = new Dinics_Algorithm();
        da.dinicMaxFlow(graph, source, sink, V);
    }
}
