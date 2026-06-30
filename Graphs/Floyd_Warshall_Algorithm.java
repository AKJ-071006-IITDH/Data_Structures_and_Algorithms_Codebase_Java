import java.util.*;
public class Floyd_Warshall_Algorithm
{
    void floyd_warshall(int graph[][])
    {
        for(int k=0; k<graph.length; k++)
        {
            for(int i=0; i<graph.length; i++)
            {
                for(int j=0; j<graph.length; j++)
                {
                    if(graph[i][k] != Integer.MAX_VALUE && graph[k][j] != Integer.MAX_VALUE )
                    {
                        if(graph[i][j] > graph[i][k] + graph[k][j])
                        {
                            graph[i][j] = graph[i][k] + graph[k][j];
                        }
                    }
                }
            }
        }

        System.out.println("\nShortest Distance Matrix (Everywhere to Everywhere):");
        for (int i = 0; i < graph.length; i++) 
        {
            for (int j = 0; j < graph.length; j++) 
            {
                if (graph[i][j] == Integer.MAX_VALUE) 
                {
                    System.out.print("INF\t"); // Print INF if there is no possible path
                } 
                else 
                {
                    System.out.print(graph[i][j] + "\t");
                }
            }
            System.out.println();
        }
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of vertices: ");
        int v = sc.nextInt();
        System.out.print("Enter the number of edges: ");
        int e = sc.nextInt();

        int graph[][] = new int[v][v];

        for(int i=0;i<v;i++)
        {
            for(int j=0;j<v;j++)
            {
                if(i==j)
                {
                    graph[i][j] = 0;
                }
                else
                {
                    graph[i][j] = Integer.MAX_VALUE;
                }
            }
        }

        System.out.println("Now enter all the edges of the graph in the format (src, dest, wt) :");
        for(int i=0;i<e;i++)
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int wt = sc.nextInt();

            graph[src][dest] = wt;
        }

        sc.close();

        Floyd_Warshall_Algorithm fwa = new Floyd_Warshall_Algorithm();
        fwa.floyd_warshall(graph);
    }
}
