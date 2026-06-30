import java.util.*;
public class Connected_Component_BFS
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

    public void bfs_util(ArrayList<ArrayList<Edge>> graph, boolean visited[], int src)
    {
        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        visited[src] = true;
        while(!q.isEmpty())
        {
            int v = q.remove();
            System.out.print(v+" ");
            for(int i=0;i<graph.get(v).size();i++)
            {
                Edge edge = graph.get(v).get(i);
                if(!visited[edge.dest])
                {
                    q.add(edge.dest);
                    visited[edge.dest] = true;
                }
            }
        }
    }

    public void BFS(ArrayList<ArrayList<Edge>> graph, boolean visited[])
    {
        int comp_idx = 1;
        for(int i=0;i<graph.size();i++)
        {
            if(!visited[i])
            {
                System.out.print("Connected Component "+comp_idx+" : ");
                bfs_util(graph,visited,i);
                comp_idx++;
                System.out.println("");
            }
        }
    }

    public static void main(String args[])
    {
        Connected_Component_BFS ccb = new Connected_Component_BFS();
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

            // Undirected graph
            graph.get(src).add(new Edge(src,dest,wt));
            graph.get(dest).add(new Edge(dest, src, wt));

        }
        sc.close();

        boolean visited[] = new boolean[v];
        for(int i=0; i<v; i++)
        {
            visited[i] = false;
        }

        ccb.BFS(graph,visited);
    }
}
