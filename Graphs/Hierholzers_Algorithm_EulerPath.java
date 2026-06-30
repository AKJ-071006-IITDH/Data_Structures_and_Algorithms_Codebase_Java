import java.util.*;
public class Hierholzers_Algorithm_EulerPath
{
    public void findEulerPath(ArrayList<ArrayList<Integer>> graph)
    {
        int inDegree[] = new int[graph.size()];
        int outDegree[] = new int[graph.size()];

        // calculating inDgrees and outDegrees
        for(int i=0; i<graph.size(); i++)
        {
            for(int j : graph.get(i))
            {
                outDegree[i]++;
                inDegree[j]++;
            }
        }

        // Finding the starting node
        int startNode = 0; // by default it is 0 for a perfect circuit
        for(int i=0; i< graph.size(); i++)
        {
            if(outDegree[i] - inDegree[i] == 1)
            {
                startNode = i;
                break;
            }
        }

        // Hierholzer's Stack Logic
        Stack<Integer> currPath = new Stack<>();
        List<Integer> finalEulerPath = new ArrayList<>();

        currPath.push(startNode);

        while(!currPath.isEmpty())
        {
            int curr = currPath.peek();

            // If the current city has remaining bridges to cross
            if(outDegree[curr] > 0)
            {
                // Grab the next bridge and PERMANENTLY REMOVE IT
                // Remove from the end of the list for O(1) speed
                int nextCity = graph.get(curr).remove(outDegree[curr] - 1);
                outDegree[curr]--;

                currPath.push(nextCity);
            }
            // If we get stuck, pop it amd add to the final answer
            else
            {
                finalEulerPath.add(currPath.pop());
            }
        }

        // Because we build the answer starting from the dead-ends, 
        // the final list is backwards. We just reverse it!
        Collections.reverse(finalEulerPath);

        System.out.println("\nSuccessfully found the Eulerian Path:");
        for (int i = 0; i < finalEulerPath.size(); i++) 
        {
            System.out.print(finalEulerPath.get(i));
            if (i < finalEulerPath.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
    }

    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int V = sc.nextInt();
        System.out.print("Enter number of edges: ");
        int E = sc.nextInt();

        // Using a simple ArrayList of Integers since we don't need weights
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++) 
        {
            graph.add(new ArrayList<Integer>());
        }

        System.out.println("Enter Directed Edges (src, dest):");
        for (int i = 0; i < E; i++) 
        {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            graph.get(src).add(dest);
        }
        sc.close();

        Hierholzers_Algorithm_EulerPath ha = new Hierholzers_Algorithm_EulerPath();
        ha.findEulerPath(graph);
    }
}
