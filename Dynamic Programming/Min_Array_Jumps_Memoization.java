import java.util.*;
public class Min_Array_Jumps_Memoization
{

    int min_jumps(int jumps[], int idx , int dp[])
    {
        if(idx==jumps.length-1)
        {
            return 0;
        }
        if(dp[idx] != -1)
        {
            return dp[idx];
        }
        if(jumps[idx]==0)
        {
            return Integer.MAX_VALUE;
        }

        int min=Integer.MAX_VALUE;
        for(int k=idx+1;k<=idx+jumps[idx] && k<jumps.length;k++)
        {
            min= Math.min(min,min_jumps(jumps,k,dp)+1);
        }
        dp[idx]= min;
        return dp[idx];
        
    }
    public static void main(String args[])
    {
        Min_Array_Jumps_Memoization majm = new Min_Array_Jumps_Memoization();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size :");
        int size = sc.nextInt();

        int jumps[] = new int[size];
        System.out.println("Enter the Jump array: ");
        for(int i=0;i<size;i++)
        {
            jumps[i] = sc.nextInt();
        }
        sc.close();
        int dp[] = new int[size];
        for(int i=0;i<size;i++)
        {
            dp[i]=-1;
        }
        System.out.println("Minimum no. of jumps required is "+majm.min_jumps(jumps, 0,dp));
    }
}
