import java.util.*;
public class MCM_Tabulation
{
    public static void main(String args[])
    {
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
            dp[i][i]=0;
        }

        for(int i=num_matrix;i>0;i--)
        {
            for(int j=i+1;j<=num_matrix;j++)
            {
                int set1_cost,set2_cost,com_cost,final_cost;
                int min_cost = Integer.MAX_VALUE;
                    
                for(int k=i;k<j;k++)
                {
                    set1_cost= dp[i][k];
                    set2_cost = dp[k+1][j];
                    com_cost = arr[i-1]*arr[k]*arr[j];

                    final_cost = set1_cost+set2_cost+com_cost;

                    min_cost = Math.min(min_cost,final_cost);
                }
                dp[i][j]=min_cost;
            }
        }

        System.out.println("The minimum cost is "+dp[1][num_matrix]);
    }    
}
