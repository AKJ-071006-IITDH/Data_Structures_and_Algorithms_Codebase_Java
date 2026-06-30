import java.util.*;
public class Dijkstra_Algorithm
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
    public static class Pair_dist implements Comparable<Pair_dist>
    {
        int ver;
        int dist;

        public Pair_dist(int ver, int dist)
        {
            this.ver = ver;
            this.dist = dist;
        }
        @Override
        public int compareTo(Pair_dist p2)
        {
            return this.dist - p2.dist ;
        }
    }

    void dijkstra(ArrayList<ArrayList<Edge>> graph, boolean visited[], int dist[], int src_ver)
    {
        PriorityQueue<Pair_dist> pq = new PriorityQueue<>();
        pq.add(new Pair_dist(src_ver, 0));

        while(!pq.isEmpty())
        {
            Pair_dist curr = pq.remove();

            if(!visited[curr.ver])
            {
                visited[curr.ver] = true;

                for(int i=0;i<graph.get(curr.ver).size();i++)
                {
                    Edge e = graph.get(curr.ver).get(i);
                    int s = e.src;
                    int d = e.dest;
                    int wt = e.wt;


                    if(dist[s] + wt < dist[d])
                    {
                        dist[d] = dist[s] + wt;
                        pq.add(new Pair_dist(d, dist[d]));
                    }
                }
            }
        }

        System.out.println("Shortest distances from Source Vertex " + src_ver + ":");
        for(int i=0; i<graph.size(); i++) 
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

            // UnDirected graph but can handle both as well
            graph.get(src).add(new Edge(src,dest,wt));
            graph.get(dest).add(new Edge(dest, src, wt));
        }

        boolean visited[] = new boolean[v];

        for(int i=0; i<v; i++)
        {
            visited[i] = false;
        }

        int src_ver;
        System.out.print("Enetr the source vertex: ");
        src_ver = sc.nextInt();

        int dist[] = new int[v];

        for(int i=0; i<v;i++)
        {
            dist[i] = Integer.MAX_VALUE;
        }
        dist[src_ver]=0;
        sc.close();

        Dijkstra_Algorithm da = new Dijkstra_Algorithm();
        da.dijkstra(graph, visited, dist, src_ver);

    }
}