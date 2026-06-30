import java.util.*;
public class All_Paths_Src_Tgt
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

    void dfs_src_tgt(ArrayList<ArrayList<Edge>> graph, int src, int tgt, ArrayList<Integer> path)
    {
        path.add(src);
        if(src==tgt)
        {
            System.out.println(path);
        }

        else
        {
            for(int i=0;i<graph.get(src).size();i++)
            {
                Edge e = graph.get(src).get(i);
                dfs_src_tgt(graph, e.dest, tgt, path);
            }
        }

        path.remove(path.size()-1);
        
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

            // Directed graph
            graph.get(src).add(new Edge(src,dest,wt));

        }

        int src, tgt;
        ArrayList<Integer> path = new ArrayList<>();
        System.out.print("Enter the source vertex: ");
        src = sc.nextInt();
        System.out.print("Enter the target vertex: ");
        tgt = sc.nextInt();

        sc.close();

        boolean visited[] = new boolean[v];

        for(int i=0; i<v; i++)
        {
            visited[i] = false;
        }

        All_Paths_Src_Tgt apst = new All_Paths_Src_Tgt();
        apst.dfs_src_tgt(graph, src, tgt, path);

    }
}