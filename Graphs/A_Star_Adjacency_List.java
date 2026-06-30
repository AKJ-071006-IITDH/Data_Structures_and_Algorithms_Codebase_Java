import java.util.*;

public class A_Star_Adjacency_List 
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

    // The Node class for the Priority Queue
    public static class Node implements Comparable<Node> 
    {
        int vertex; // We just track the vertex ID now, not the row/col
        int g;      // Exact distance from start
        int f;      // Total estimated cost (g + h)

        public Node(int vertex, int g, int f) 
        {
            this.vertex = vertex;
            this.g = g;
            this.f = f;
        }

        @Override
        public int compareTo(Node n2) 
        {
            return this.f - n2.f; // Sort by lowest total estimated cost
        }
    }

    // The Compass: We pass the physical X and Y coordinates to find the distance
    public int heuristic(int x1, int y1, int x2, int y2) 
    {
        // Manhattan Distance
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    public void aStar(ArrayList<ArrayList<Edge>> graph, int xCoords[], int yCoords[], int src, int target) 
    {
        int V = graph.size();
        
        int gScore[] = new int[V];
        for (int i = 0; i < V; i++) 
        {
            gScore[i] = Integer.MAX_VALUE;
        }
        gScore[src] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>();
        
        // Calculate the starting heuristic using the coordinate arrays!
        int startH = heuristic(xCoords[src], yCoords[src], xCoords[target], yCoords[target]);
        pq.add(new Node(src, 0, startH));

        while (!pq.isEmpty()) 
        {
            Node curr = pq.remove();

            // SUCCESS!
            if (curr.vertex == target) 
            {
                System.out.println("\nTarget Reached!");
                System.out.println("Shortest path cost to Vertex " + target + ": " + curr.g);
                return; 
            }

            // Skip outdated paths
            if (curr.g > gScore[curr.vertex]) 
            {
                continue;
            }

            // Standard Adjacency List Traversal
            for (int i = 0; i < graph.get(curr.vertex).size(); i++) 
            {
                Edge e = graph.get(curr.vertex).get(i);
                int neighbor = e.dest;
                int wt = e.wt;

                int tentativeG = curr.g + wt;

                // RELAXATION
                if (tentativeG < gScore[neighbor]) 
                {
                    gScore[neighbor] = tentativeG;

                    // To calculate 'h' for the neighbor, we look up its coordinates!
                    int h = heuristic(xCoords[neighbor], yCoords[neighbor], xCoords[target], yCoords[target]);
                    int f = tentativeG + h;

                    pq.add(new Node(neighbor, tentativeG, f));
                }
            }
        }
        System.out.println("Target is completely blocked off. Unreachable!");
    }

    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of vertices: ");
        int v = sc.nextInt();
        System.out.print("Enter the number of edges: ");
        int e = sc.nextInt();

        ArrayList<ArrayList<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < v; i++) 
        {
            graph.add(new ArrayList<Edge>());
        }

        // --- THE NEW STEP: TRACKING COORDINATES ---
        int xCoords[] = new int[v];
        int yCoords[] = new int[v];
        
        System.out.println("Enter the X and Y coordinates for each vertex:");
        for (int i = 0; i < v; i++) 
        {
            System.out.print("Vertex " + i + " -> X: ");
            xCoords[i] = sc.nextInt();
            System.out.print("Vertex " + i + " -> Y: ");
            yCoords[i] = sc.nextInt();
        }

        System.out.println("Now enter all the edges (src, dest, wt):");
        for (int i = 0; i < e; i++) 
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int wt = sc.nextInt();

            // Undirected graph
            graph.get(src).add(new Edge(src, dest, wt));
            graph.get(dest).add(new Edge(dest, src, wt));
        }

        System.out.print("Enter the Source Vertex: ");
        int src = sc.nextInt();
        System.out.print("Enter the Target Vertex: ");
        int target = sc.nextInt();
        sc.close();

        A_Star_Adjacency_List aStarAlgo = new A_Star_Adjacency_List();
        aStarAlgo.aStar(graph, xCoords, yCoords, src, target);
    }
}