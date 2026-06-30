import java.util.*;
public class Minimum_Partitioning_Memoization
{

    int min_diff(int arr[],int idx,int sum1,int dp[][])
    {
        if(idx==arr.length || sum1==0)
        {
            return 0;
        }

        if(dp[idx][sum1] != -1)
        {
            return dp[idx][sum1];
        }
        if(arr[idx]<=sum1)
        {
            int include=arr[idx]+min_diff(arr,idx+1,sum1-arr[idx],dp);
            int exclude=min_diff(arr,idx+1,sum1,dp);
            dp[idx][sum1]=Math.max(include,exclude);
        }
        else
        {
            dp[idx][sum1]= min_diff(arr, idx+1, sum1, dp);
        }
        return dp[idx][sum1];
    }
    public static void main(String args[])
    {
        Minimum_Partitioning_Memoization mpm = new Minimum_Partitioning_Memoization();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size= sc.nextInt();

        int numbers[] = new int[size];
        int sum=0;
        for(int i=0;i<size;i++)
        {
            numbers[i] = sc.nextInt();
            sum+=numbers[i];
        }
        sc.close();

        int dp[][] = new int[size+1][sum/2 +1];
        for(int i=0;i<=size;i++)
        {
            for(int j=0;j<=(sum/2);j++)
            {
                dp[i][j] =-1;
            }
        }

        int set1_sum = mpm.min_diff(numbers, 0,sum/2,dp);
        int set2_sum = sum-set1_sum;

        System.out.println("The minimum diff is "+(set2_sum-set1_sum));
    }
}
