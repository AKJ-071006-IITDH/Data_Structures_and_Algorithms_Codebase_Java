import java.util.*;
public class Minimum_Partition_Tabulation
{
    public static void main(String args[])
    {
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
            dp[i][0] =0;
        }

        for(int j=0;j<= sum/2;j++)
        {
            dp[size][j] =0;
        }

        for(int i=size-1;i>=0;i--)
        {
            for(int j=1;j<= sum/2;j++)
            {
                if(numbers[i]<=j)
                {
                    int include= numbers[i]+dp[i+1][j-numbers[i]];
                    int exclude = dp[i+1][j];

                    dp[i][j] = Math.max(include,exclude);
                }
                else
                {
                    dp[i][j] = dp[i+1][j];
                }
            }
        }

        int set1_sum = dp[0][sum/2];
        int set2_sum = sum-set1_sum;
        System.out.println("The minimum diff is "+(set2_sum-set1_sum));
    }
}
