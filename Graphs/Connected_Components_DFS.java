import java.util.*;
public class Connected_Components_DFS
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

    public void dfs_util(ArrayList<ArrayList<Edge>> graph, boolean visited[], int src)
    {
        System.out.print(src+" ");
        visited[src]=true;
        for(int i=0; i<graph.get(src).size();i++)
        {
            Edge edge = graph.get(src).get(i);
            if(!visited[edge.dest])
            {
                dfs_util(graph,visited,edge.dest);
            }
        }
    }

    public void DFS(ArrayList<ArrayList<Edge>> graph, boolean visited[])
    {
        int comp_idx = 1;
        for(int i=0; i<graph.size();i++)
        {
            if(!visited[i])
            {
                System.out.print("Connected Component "+comp_idx+" : ");
                dfs_util(graph, visited,i);
                comp_idx++;
                System.out.println("");
            }
        }
    }

    public static void main(String args[])
    {
        Connected_Components_DFS ccd = new Connected_Components_DFS();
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

        ccd.DFS(graph,visited);
    }
}