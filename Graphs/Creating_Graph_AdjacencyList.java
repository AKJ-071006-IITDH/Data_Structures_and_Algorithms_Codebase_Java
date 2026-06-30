import java.util.*;
public class Creating_Graph_AdjacencyList
{
    public static class Edge
    {
        int src;
        int dest;
        int wt;

        public Edge(int src,int dest,int wt)
        {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }

    }

    void printAdjList(ArrayList<Edge> Graph[])
    {
        System.out.println("Adjacency List of the Graph:(src,dest,wt)");
        for(int i=0;i<Graph.length;i++)
        {
            System.out.print("Vertex "+i+"-> ");
            for(int j=0;j<Graph[i].size();j++)
            {
                Edge edge = Graph[i].get(j);
                System.out.print("["+edge.src+","+edge.dest+","+edge.wt+"]  ");
            }
            System.out.println();
        }
    }
    public static void main(String args[])
    {
        Creating_Graph_AdjacencyList cgadjl = new Creating_Graph_AdjacencyList();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of vertices:");
        int vertices = sc.nextInt();
        System.out.print("Enter the number of edges:");
        int edges = sc.nextInt();

        @SuppressWarnings("unchecked")
        ArrayList<Edge> graph[] = (ArrayList<Edge>[]) new ArrayList[vertices];

        for(int i=0;i<vertices;i++)
        {
            graph[i] = new ArrayList<Edge>();
        }
        System.out.println("Now enter all your edges in the format(src,dest,wt):");
        for(int i=0;i<edges;i++)
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int wt = sc.nextInt();

            //Undirected Graph
            graph[src].add(new Edge(src,dest,wt));
            graph[dest].add(new Edge(dest,src,wt));
        }
        sc.close();
        cgadjl.printAdjList(graph);
    }
}