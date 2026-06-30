// A DAG has atleast one vertex with in-degree 0 and one vertex with out-degree 0
import java.util.*;
public class Cycle_Detection_DirectedGraphs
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


    void cycle_detection_kahn(ArrayList<ArrayList<Edge>> graph, int in_degree[], int v_cnt) // visited array is redundant here
    {
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<graph.size();i++)
        {
            if(in_degree[i]==0)
            {
                q.add(i);
            }
        }
        int count=0;
        while(!q.isEmpty())
        {
            int v = q.poll();
            count++;
            for(int i=0;i<graph.get(v).size();i++)
            {
                Edge e = graph.get(v).get(i);
                in_degree[e.dest]--;
                if(in_degree[e.dest]==0)
                {
                    q.add(e.dest);
                }
            }
        }

        if(count == v_cnt)
        {
            System.out.println("No cycle Exists.");
        }
        else
        {
            System.out.println("Cycle Detected");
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

        // boolean visited[] = new boolean[v];

        // for(int i=0; i<v; i++)
        // {
        //     visited[i] = false;
        // }

        int in_deg[] = new int[v];

        for(int i=0;i<v;i++)
        {
            for(int j=0;j<graph.get(i).size();j++)
            {
                Edge ed = graph.get(i).get(j);
                in_deg[ed.dest]++;
            }
        }

        Cycle_Detection_DirectedGraphs cddg = new Cycle_Detection_DirectedGraphs();
        cddg.cycle_detection_kahn(graph, in_deg, v);
    }
}