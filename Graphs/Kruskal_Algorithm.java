import java.util.*;

public class Kruskal_Algorithm 
{
    // 1. The Edge Class (Now implements Comparable so we can sort the bucket!)
    public static class Edge implements Comparable<Edge> 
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

        @Override
        public int compareTo(Edge e2) 
        {
            return this.wt - e2.wt; // Sort ascending by weight
        }
    }

    // 2. The Disjoint Set (The Cycle Detector)
    public static class DisjointSet 
    {
        int parent[];

        public DisjointSet(int V) 
        {
            parent = new int[V];
            for(int i = 0; i < V; i++) 
            {
                parent[i] = i; // Everyone starts as their own boss
            }
        }

        public int find(int x) 
        {
            if(parent[x] == x) 
            {
                return x;
            }
            // Path Compression: Point directly to the top boss
            parent[x] = find(parent[x]);
            return parent[x];
        }

        public void union(int x, int y) 
        {
            int bossX = find(x);
            int bossY = find(y);

            if(bossX != bossY) 
            {
                parent[bossY] = bossX; // Merge the networks
            }
        }
    }

    // 3. The Core Algorithm
    public void kruskalsMST(ArrayList<Edge> edges, int V) 
    {
        // Step 1: Sort all edges from cheapest to most expensive
        Collections.sort(edges);

        // Step 2: Initialize the Disjoint Set
        DisjointSet ds = new DisjointSet(V);

        int finalMSTCost = 0;
        int edgesPlaced = 0; // We only need V - 1 edges!

        System.out.println("Edges selected for the Minimum Spanning Tree:");

        // Step 3: Iterate through the sorted edges
        for(int i = 0; i < edges.size(); i++) 
        {
            Edge currentEdge = edges.get(i);

            int bossSrc = ds.find(currentEdge.src);
            int bossDest = ds.find(currentEdge.dest);

            // Step 4: If they have different bosses, it's NOT a cycle!
            if(bossSrc != bossDest) 
            {
                // Connect them
                ds.union(currentEdge.src, currentEdge.dest);
                finalMSTCost += currentEdge.wt;
                edgesPlaced++;

                System.out.println(currentEdge.src + " -- " + currentEdge.dest + " (Cost: " + currentEdge.wt + ")");

                // Step 5: Early Exit
                if(edgesPlaced == V - 1) 
                {
                    break;
                }
            }
        }

        System.out.println("The absolute minimum cost to connect all cities is: " + finalMSTCost);
    }

    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of vertices: ");
        int v = sc.nextInt();
        System.out.print("Enter the number of edges: ");
        int e = sc.nextInt();

        // The "Giant Bucket" of edges. No 2D ArrayList needed!
        ArrayList<Edge> edges = new ArrayList<>();

        System.out.println("Enter the edges in the format of (src, dest, wt):");
        for(int i = 0; i < e; i++) 
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int wt = sc.nextInt();

            // Notice we only add it ONCE. 
            // In Kruskal's, an edge inherently connects both sides.
            edges.add(new Edge(src, dest, wt));
        }
        sc.close();

        Kruskal_Algorithm ka = new Kruskal_Algorithm();
        ka.kruskalsMST(edges, v);
    }
}