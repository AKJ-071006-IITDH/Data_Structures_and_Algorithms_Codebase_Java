import java.util.*;
public class HasPath
{
    public static class Edge{
        int src;
        int dest;
        int wt;

        public Edge(int src , int dest , int wt)
        {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    boolean Breadth_First_Search(ArrayList<Edge> graph[], boolean visited1[],int src,int dest)
    {
        //First visit all your neighbours
        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        visited1[src]=true;
        while(!q.isEmpty())
        {
            int v = q.remove();
            if(v==dest)
            {
                return true;
            }
            for(int j=0;j<graph[v].size();j++)// Going to all the neighbours of vertex v
            {
                Edge edge = graph[v].get(j);
                if(visited1[edge.dest]!=true)//Checking if the neighbour is visited/not
                {
                    q.add(edge.dest);//if not visited , add that vertex into the queue
                    visited1[edge.dest] = true;//And mark it visited
                }
            }
        }
        return false;
    }

    boolean Depth_First_Search(ArrayList<Edge> graph[],boolean visited2[],int src,int dest)
    {
        //Keep visiting your first neighbour
        if(src==dest)
        {
            return true;
        }
        visited2[src]= true;//marking it as visited
        for(int i=0;i<graph[src].size();i++)
        {
            Edge edge = graph[src].get(i);//Taking the first neighbour of the curr vertex
            if(visited2[edge.dest] != true)//if not visited
            {
                if(Depth_First_Search(graph, visited2, edge.dest,dest))//recursively call the dfs function with the vertex as the curr neighbour
                {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String args[])
    {
        HasPath hp = new HasPath();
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
        System.out.println("Enter the source and dest between which you want to find the Path:");
        int src = sc.nextInt();
        int dest = sc.nextInt();
        sc.close();

        boolean visited[] = new boolean[vertices];
        for(int i=0;i<vertices;i++)
        {
            visited[i] = false;
        }
        
        System.out.println("Whether path Exists(Using BFS):");
        if(hp.Breadth_First_Search(graph, visited, src,dest))
        {
            System.out.println("YES");
        }
        else
        {
            System.out.println("NO");
        }
        for(int i=0;i<vertices;i++)
        {
            visited[i] = false;
        }

        System.out.println("Whether path Exists(Using DFS)");
        if(hp.Depth_First_Search(graph, visited, src,dest))
        {
            System.out.println("YES");
        }
        else
        {
            System.out.println("NO");
        }
    }
}
