import java.util.*;
public class Cycle_Detection_Directed_DFS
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
    
    boolean cycle_detect_util(ArrayList<ArrayList<Edge>> graph, boolean recursion_stack[], boolean visited[], int curr)
    {
        visited[curr] = true;
        recursion_stack[curr] = true;

        for(int i=0;i<graph.get(curr).size();i++)
        {
            Edge e = graph.get(curr).get(i);

            if(recursion_stack[e.dest])
            {
                return true;
            }

            if(!visited[e.dest])
            {
                if(cycle_detect_util(graph, recursion_stack, visited, e.dest))
                {
                    return true;
                }
            }
        }
        recursion_stack[curr] = false;
        return false;
    }

    boolean cycle_detect_dfs(ArrayList<ArrayList<Edge>> graph,boolean recursion_stack[], boolean visited[])
    {
        for(int i=0;i<graph.size();i++)
        {
            if(!visited[i])
            {
                if(cycle_detect_util(graph, recursion_stack,visited,i))
                {
                    return true;
                }
            }
        }
        return false;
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
        boolean recursion_stack[] = new boolean[v]; // To track the active nodes in my current path that is being explored

        for(int i=0; i<v; i++)
        {
            visited[i] = false;
            recursion_stack[i] = false;
        }

        Cycle_Detection_Directed_DFS cddd = new Cycle_Detection_Directed_DFS();

        if(cddd.cycle_detect_dfs(graph, recursion_stack, visited))
        {
            System.out.println("Cycle Exists!!");
        }
        else
        {
            System.out.println("No Cycle Exists !!");
        }
        
    }
}