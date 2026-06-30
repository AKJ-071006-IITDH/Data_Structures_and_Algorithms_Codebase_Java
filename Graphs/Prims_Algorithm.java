import java.util.*;
public class Prims_Algorithm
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

    public static class Pair implements Comparable<Pair>
    {
        int vertex;
        int cost;

        public Pair(int vertex, int cost)
        {
            this.vertex = vertex;
            this.cost = cost;
        }

        @Override
        public int compareTo(Pair p2)
        {
            return this.cost - p2.cost;
        }
    }

    public void primsMST(ArrayList<ArrayList<Edge>> graph)
    {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        boolean inMST[] = new boolean[graph.size()];

        pq.add(new Pair(0,0));

        int finalMSTCost = 0;

        while(!pq.isEmpty())
        {
            Pair curr = pq.remove();

            if(inMST[curr.vertex])
            {
                continue;
            }
            System.out.print(curr.vertex+" -> ");

            inMST[curr.vertex] = true;

            finalMSTCost += curr.cost;

            for(int i=0; i<graph.get(curr.vertex).size(); i++)
            {
                Edge e = graph.get(curr.vertex).get(i);

                if(!inMST[e.dest])
                {
                    pq.add(new Pair(e.dest, e.wt));
                }
            }
        }
        System.out.println();
        System.out.println("The absolute minimum cost to connect all cities is : "+ finalMSTCost);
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

        System.out.println("Enter edges (src, dest, wt):");
        for (int i = 0; i < e; i++) 
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int wt = sc.nextInt();

            // MSTs are almost exclusively for Undirected Graphs!
            graph.get(src).add(new Edge(src, dest, wt));
            graph.get(dest).add(new Edge(dest, src, wt));
        }
        sc.close();

        Prims_Algorithm pa = new Prims_Algorithm();
        pa.primsMST(graph);
    }
}
