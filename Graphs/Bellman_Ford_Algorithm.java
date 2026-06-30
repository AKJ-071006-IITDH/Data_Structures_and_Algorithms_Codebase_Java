import java.util.*;
public class Bellman_Ford_Algorithm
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

    void bellmanFord(ArrayList<ArrayList<Edge>> graph, int dist[], int src_ver)
    {
        for(int i=0; i<graph.size()-1; i++)
        {
            for(int j=0; j<graph.size();j++)
            {
                for(int k=0; k<graph.get(j).size(); k++)
                {
                    Edge e = graph.get(j).get(k);
                    int s = e.src;
                    int d = e.dest;
                    int wt = e.wt;

                    // RELAXATION
                    // Important: We must check dist[s] != Integer.MAX_VALUE to prevent 
                    // integer overflow when adding 'wt' to Infinity!


                    if(dist[s] != Integer.MAX_VALUE && dist[s]+wt < dist[d])
                    {
                        dist[d] = dist[s] + wt;
                    }
                }
            }
        }

        for(int i=0; i< graph.size(); i++)
        {
            for(int j=0; j<graph.get(i).size(); j++)
            {
                Edge e = graph.get(i).get(j);
                int s = e.src;
                int d = e.dest;
                int wt = e.wt;

                // If a distance STILL updates after V-1 passes, a negative cycle exists!
                if(dist[s] != Integer.MAX_VALUE && dist[s] + wt < dist[d])
                {
                    System.out.println("CRITICAL ERROR: Negative Weight Cycle Detected!");
                    return;
                }
            }
        }

        System.out.println("Shortest distances from Source Vertex " + src_ver + ":");
        for(int i = 0; i < graph.size(); i++)
        {
            System.out.println("To Vertex " + i + " -> Cost: " + dist[i]);
        }
    }

    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of vertices: ");
        int v = sc.nextInt();
        System.out.print("Enter the number of edges: ");
        int e = sc.nextInt();

        ArrayList<ArrayList<Edge>> graph = new ArrayList<>();
        for(int i = 0; i < v; i++) 
        {
            graph.add(new ArrayList<Edge>());
        }

        System.out.println("Now enter all the edges of the graph in the format (src, dest, wt):");
        for(int i = 0; i < e; i++) 
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int wt = sc.nextInt();

            // Directed Graph! (Bellman-Ford is usually run on Directed Graphs 
            // because an Undirected negative edge immediately creates a 2-node cycle)
            graph.get(src).add(new Edge(src, dest, wt));
        }

        System.out.print("Enter the source vertex: ");
        int src_ver = sc.nextInt();
        sc.close();

        int dist[] = new int[v];

        for(int i=0; i<v;i++)
        {
            dist[i] = Integer.MAX_VALUE;
        }
        dist[src_ver]=0;

        Bellman_Ford_Algorithm bfa = new Bellman_Ford_Algorithm();
        bfa.bellmanFord(graph, dist, src_ver);
    }
}
