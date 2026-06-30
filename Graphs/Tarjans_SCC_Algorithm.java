import java.util.*;

public class Tarjans_SCC_Algorithm 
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

    int time = 0;

    public void dfs(ArrayList<ArrayList<Edge>> graph, int curr, int dt[], int low[], Stack<Integer> stack, boolean inStack[]) 
    {
        time++;
        dt[curr] = time;
        low[curr] = time;
        
        stack.push(curr);
        inStack[curr] = true;

        for(int i = 0; i < graph.get(curr).size(); i++) 
        {
            Edge e = graph.get(curr).get(i);
            int neighbor = e.dest;

            // If neighbor is totally unvisited, explore it
            if(dt[neighbor] == 0) 
            {
                dfs(graph, neighbor, dt, low, stack, inStack);
                // Update escape route
                low[curr] = Math.min(low[curr], low[neighbor]);
            } 
            // If neighbor is ALREADY in the stack, it's a back-edge inside our current bubble!
            else if(inStack[neighbor]) 
            {
                low[curr] = Math.min(low[curr], dt[neighbor]);
            }
        }

        // THE SCC CONDITION: Are we the "Head" of the bubble?
        if(low[curr] == dt[curr]) 
        {
            System.out.print("SCC -> ");
            int poppedNode;
            
            // Pop everything out of the bubble until we pop the Head itself
            do{
                poppedNode = stack.pop();
                inStack[poppedNode] = false;
                System.out.print(poppedNode + " ");
            }while (poppedNode != curr);
            
            System.out.println(); // Move to the next line for the next SCC
        }
    }

    public void getSCCs(ArrayList<ArrayList<Edge>> graph, int V) 
    {
        int dt[] = new int[V];
        int low[] = new int[V];
        boolean inStack[] = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        // dt starting at 0 means "unvisited"
        for(int i = 0; i < V; i++) 
        {
            if (dt[i] == 0) 
            {
                dfs(graph, i, dt, low, stack, inStack);
            }
        }
    }

    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of vertices: ");
        int V = sc.nextInt();
        System.out.print("Enter number of edges: ");
        int E = sc.nextInt();

        ArrayList<ArrayList<Edge>> graph = new ArrayList<>();
        for(int i = 0; i < V; i++) 
        {
            graph.add(new ArrayList<Edge>());
        }

        System.out.println("Enter edges (src, dest):");
        for(int i = 0; i < E; i++) 
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            
            // SCCs only exist in Directed Graphs!
            graph.get(src).add(new Edge(src, dest));
        }
        sc.close();

        Tarjans_SCC_Algorithm tsa = new Tarjans_SCC_Algorithm();
        tsa.getSCCs(graph, V);
    }
}