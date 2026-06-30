import java.util.*;
public class Target_Sum_Tabulation
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];

        System.out.println("Enter the array: ");
        for(int i=0;i<size;i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the Target Sum: ");
        int target = sc.nextInt();
        sc.close();

        boolean dp[][] = new boolean[size+1][target+1];

        for(int i=0;i<=size;i++)
        {
            dp[i][0] = true;
        }

        for(int i=size-1;i>=0;i--)
        {
            for(int rem_sum = 0;rem_sum<=target;rem_sum++)
            {
                boolean include = false;
                if(arr[i]<=rem_sum)
                {
                    include = dp[i+1][rem_sum-arr[i]];
                }
                boolean exclude = dp[i+1][rem_sum];
                dp[i][rem_sum] = include|| exclude;
            }
        }

        if(dp[0][target])
        {
            System.out.println("Subset exist.\n");
        }
        else
        {
            System.out.println("No subsets exist.\n");
        }

    }
}
