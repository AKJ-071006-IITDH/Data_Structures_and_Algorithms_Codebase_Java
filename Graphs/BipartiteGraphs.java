// Use the concept of Graph Coloring
// Approach 1 : color the entire graph , find the chromatic number and check if it is equal to 2 or not
// Correct but finding the chromatic number is a NP-hard problem
// Approach 2 : Just check if at any time , more than 2 colors are reuired , terminate the code

import java.util.*;
public class BipartiteGraphs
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

    public boolean graph_color_util(ArrayList<ArrayList<Edge>> graph, boolean visited[], int color[], int src)
    {
        visited[src] = true;
        for(int i=0;i<graph.get(src).size(); i++)
        {
            Edge edge = graph.get(src).get(i);
            if(color[edge.dest] == color[src])
            {
                return false;
            }
            else if(color[edge.dest] == -1)
            {
                color[edge.dest] = (color[src]==0)?1:0 ;
                if(!graph_color_util(graph, visited, color, edge.dest))
                {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean Graph_coloring(ArrayList<ArrayList<Edge>> graph, boolean visited[], int color[]) // Visited array is redudant , it can be managed by just the color array also if wanted 
    {
        for(int i=0;i<graph.size();i++)
        {
            if(!visited[i])
            {
                color[i] = 0;
                if(!graph_color_util(graph, visited,color,i))
                {
                    return false;
                }
            }
        }
        return true;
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

            // Undirected graph
            graph.get(src).add(new Edge(src,dest,wt));
            graph.get(dest).add(new Edge(dest, src, wt));

        }
        sc.close();

        boolean visited[] = new boolean[v];
        int color[] = new int[v];

        for(int i=0; i<v; i++)
        {
            visited[i] = false;
            color[i] = -1;  // No color: -1 , Color 1: 0 , Color 2: 1
        }

        BipartiteGraphs bg = new BipartiteGraphs();
        if(bg.Graph_coloring(graph, visited, color)) 
        {
            System.out.println("Graph is Bipartite");
        } 
        else 
        {
            System.out.println("Graph is NOT Bipartite");
        }
    }
}

