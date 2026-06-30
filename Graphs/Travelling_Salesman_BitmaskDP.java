// Our memory table will be a 2D array: dp[mask][current_city].
// It answers the question: "If my checklist looks like mask, and
// I am currently standing in current_city, what is the minimum cost
// to finish the rest of the tour and go home?"

import java.util.*;
public class Travelling_Salesman_BitmaskDP
{
    int N;
    int dist[][];
    int dp[][];

    // The All cities Visited target mask
    int VISITED_ALL;

    public Travelling_Salesman_BitmaskDP(int N, int dist[][])
    {
        this.N = N;
        this.dist = dist;
        this.VISITED_ALL = (1 << N) - 1;

        // DP Table: Number of possible masks (2^N) x Number of Cities (N)
        this.dp = new int[1 << N][N];

        for(int i=0; i< (1 << N); i++)
        {
            for(int j =0; j<N ; j++)
            {
                dp[i][j] = -1;
            }
        }
    }

    public int tsp(int mask, int currentCity)
    {
        if(mask == VISITED_ALL)
        {
            return dist[currentCity][0]; // Return the cost to go from currenntCity to City 0
        }

        // Have we already solved this exact scenario before?
        if(dp[mask][currentCity] != -1)
        {
            return dp[mask][currentCity];
        }

        int minCost = Integer.MAX_VALUE;

        for(int nextCity = 0; nextCity < N; nextCity++)
        {
            if((mask & (1 << nextCity)) == 0)
            {
                int newMask = mask | (1 << nextCity);
                int cost = dist[currentCity][nextCity] + tsp(newMask, nextCity);

                minCost = Math.min(minCost, cost);
            }
        }

        return dp[mask][currentCity] = minCost;
    }

    public static void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the total number of cities (N): ");
        int n = sc.nextInt();

        int distanceMatrix[][] = new int[n][n];

        System.out.println("Enter the Adjacency Matrix (Distance from City i to City j):");
        for (int i = 0; i < n; i++) 
        {
            for (int j = 0; j < n; j++) 
            {
                distanceMatrix[i][j] = sc.nextInt();
            }
        }
        sc.close();

        Travelling_Salesman_BitmaskDP tspSolver = new Travelling_Salesman_BitmaskDP(n, distanceMatrix);
        
        // We start our tour at City 0.
        // The initial mask is 1 (binary '0001'), meaning ONLY City 0 has been visited.
        int initialMask = 1; 
        int startingCity = 0;
        
        int shortestTour = tspSolver.tsp(initialMask, startingCity);
        
        System.out.println("\nThe absolute minimum cost to complete the TSP tour is: " + shortestTour);
    }
}
