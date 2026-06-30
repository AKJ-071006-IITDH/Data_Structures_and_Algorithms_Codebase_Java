// Directed Acyclic Graph is directed graph with no cycles
// Topological sorting is used only for DAGs (Using DFS)
// It is a linear order of vertices such that every directed edge u->v, the vertex u comes before v in the order.

import java.util.*;
public class Topological_Sorting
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

    void topological_util(ArrayList<ArrayList<Edge>> graph, boolean visited[], int src, Stack<Integer> s)
    {
        visited[src] = true;
        for(int i=0;i<graph.get(src).size();i++)
        {
            Edge e = graph.get(src).get(i);
            if(!visited[e.dest])
            {
                topological_util(graph, visited, e.dest, s);
            }
        }
        s.push(src);
    }

    void toplogical_sort(ArrayList<ArrayList<Edge>> graph, boolean visited[])
    {
        Stack<Integer> s = new Stack<Integer>();
        for(int i=0;i<graph.size();i++)
        {
            if(!visited[i])
            {
                topological_util(graph, visited, i,s);
            }
        }
        System.out.print("Topological sorting: ");
        while(!s.isEmpty())
        {
            System.out.print(s.pop()+" ");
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

            // Directed graph
            graph.get(src).add(new Edge(src,dest,wt));

        }
        sc.close();

        boolean visited[] = new boolean[v];

        for(int i=0; i<v; i++)
        {
            visited[i] = false;
        }

        Topological_Sorting ts = new Topological_Sorting();

        ts.toplogical_sort(graph, visited);
       
    }
}