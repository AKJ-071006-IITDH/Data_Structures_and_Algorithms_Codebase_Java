import java.util.*;
public class ZeroOne_BFS
{
    public static class Edge
    {
        int src ;
        int dest;
        int wt;

        public Edge(int src, int dest, int wt)
        {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    public void zeroone_bfs(ArrayList<ArrayList<Edge>> graph, int src_ver, int dist[])
    {
        Deque<Integer> deque = new ArrayDeque<>();
        deque.addFirst(src_ver);

        while(!deque.isEmpty())
        {
            int curr = deque.removeFirst();

            for(int i=0;i< graph.get(curr).size(); i++)
            {
                Edge e = graph.get(curr).get(i);

                if(dist[curr] + e.wt < dist[e.dest])
                {
                    dist[e.dest] = dist[curr] + e.wt;

                    if(e.wt == 0)
                    {
                        deque.addFirst(e.dest);
                    }
                    else
                    {
                        deque.addLast(e.dest);
                    }
                }
            }
        }

        System.out.println("0-1 BFS Shortest distances from Vertex " + src_ver + ":");
        for (int i = 0; i < graph.size(); i++) 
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
        for(int i=0;i<v;i++)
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
            graph.get(src).add(new Edge(src, dest, wt));
            graph.get(dest).add(new Edge(dest, src, wt));
        }

        System.out.print("Enter the Source vertex: ");
        int src = sc.nextInt();

        int dist[] = new int[v];
        for(int i=0; i<v; i++)
        {
            dist[i] = Integer.MAX_VALUE;
        }

        dist[src] = 0;
        sc.close();

        ZeroOne_BFS zbfs = new ZeroOne_BFS();
        zbfs.zeroone_bfs(graph, src, dist);
    }
}
