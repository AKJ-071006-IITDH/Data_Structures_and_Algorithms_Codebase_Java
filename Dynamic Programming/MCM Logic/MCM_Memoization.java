import java.util.*;
public class MCM_Memoization
{

    int min_cost_mtx(int arr[], int i, int j, int dp[][])
    {
        if(i==j)
        {
            return 0;
        }

        if(dp[i][j] != -1)
        {
            return dp[i][j];
        }

        int set1_cost, set2_cost, com_cost, final_cost;
        int min_cost= Integer.MAX_VALUE;
        for(int k=i;k<j;k++)
        {
            set1_cost = min_cost_mtx(arr,i,k,dp);
            set2_cost = min_cost_mtx(arr,k+1,j,dp);
            com_cost = arr[i-1]*arr[k]*arr[j];

            final_cost = set1_cost+set2_cost+com_cost;

            min_cost = Math.min(final_cost,min_cost);
        }
        dp[i][j] = min_cost;
        return dp[i][j];
    }
    public static void main(String args[])
    {
        MCM_Memoization mcmm = new MCM_Memoization();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no. of matrices: ");
        int num_matrix = sc.nextInt();

        int arr[] = new int[num_matrix+1];
        System.out.println("Enter the arr of sizes: ");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]= sc.nextInt();
        }
        sc.close();

        int dp[][] = new int[num_matrix+1][num_matrix+1];
        for(int i=0;i<=num_matrix;i++)
        {
            for(int j=0;j<=num_matrix;j++)
            {
                dp[i][j] = -1;
            }
        }

        System.out.println("The min cost is "+mcmm.min_cost_mtx(arr, 1, num_matrix,dp));
    }    
}
