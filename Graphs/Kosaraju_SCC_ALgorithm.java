import java.util.*;
public class Kosaraju_SCC_ALgorithm
{
    public static class Edge
    {
        int src;
        int dest;
        public Edge(int src, int dest)
        {
            this.src = src;
            this.dest = dest;
        }
    }

    // Step 1: Fill the stack basec on exit time;
    public void dfs1(ArrayList<ArrayList<Edge>> graph, int curr, boolean visited[], Stack<Integer> stack)
    {
        visited[curr] = true;
        for(int i=0; i<graph.get(curr).size(); i++)
        {
            Edge e = graph.get(curr).get(i);
            if(!visited[e.dest])
            {
                dfs1(graph, e.dest, visited, stack);
            }
        }
        // Only push to stack when we are completely stuck and have no where else to go
        stack.push(curr);
    }

    // Step 3: Second dfs to isolate the (SCC)
    public void dfs2(ArrayList<ArrayList<Edge>> transpose, int curr, boolean visited[])
    {
        visited[curr] = true;
        System.out.print(curr+" ");

        for(int i=0; i<transpose.get(curr).size(); i++)
        {
            Edge e = transpose.get(curr).get(i);
            if(!visited[e.dest])
            {
                dfs2(transpose, e.dest, visited);
            }
        }

    }

    public void kosaraju(ArrayList<ArrayList<Edge>> graph, boolean visited[], Stack<Integer> stack)
    {
        // 1. filling the stack with the dfs
        for(int i=0; i< graph.size(); i++)
        {
            if(!visited[i])
            {
                dfs1(graph, i, visited, stack);
            }
        }

        // 2. Transposing the graph
        ArrayList<ArrayList<Edge>> transpose = new ArrayList<>();
        for(int i=0; i< graph.size(); i++)
        {
            transpose.add(new ArrayList<Edge>());
        }

        for(int i=0; i< graph.size(); i++)
        {
            for(int j=0; j<graph.get(i).size(); j++)
            {
                Edge e = graph.get(i).get(j);
                // Reversing the direction src--> dest ; dest --> src
                transpose.get(e.dest).add(new Edge(e.dest, e.src));
            }
        }

        // 3. Pop the vertices from the stack and run DFS on the transposed graph
        // Reset the visited array
        for(int i=0; i< transpose.size(); i++)
        {
            visited[i] = false;
        }

        System.out.println("Strongly Connected Components (SCC): ");
        while(!stack.isEmpty())
        {
            int curr = stack.pop();

            if(!visited[curr])
            {
                System.out.print("SCC -> ");
                dfs2(transpose, curr, visited);
                System.out.println();
            }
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
        for(int i=0; i<v ; i++)
        {
            graph.add(new ArrayList<Edge>());
        }

        System.out.println("Enter the edges in the format (src, dest) :");
        for(int i=0;i<e; i++)
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();

            // SCC only exist in Directed Graphs
            graph.get(src).add(new Edge(src, dest));
        }
        sc.close();

        boolean visited[] = new boolean[v];
        Stack<Integer> stack = new Stack<>();

        Kosaraju_SCC_ALgorithm ksa = new Kosaraju_SCC_ALgorithm();
        ksa.kosaraju(graph, visited, stack);
    }
}
