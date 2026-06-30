import java.util.*;
// Time Complexity: O(n)
public class Climbing_Stairs_Tabulation // Dynamic Programming: Tabulation
{
    public static void main(String args[])
    {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        int level = sc.nextInt();

        int dp[] = new int[level+2];
        for(int i=0;i<dp.length;i++)
        {
            dp[i]=0;
        }
        dp[level]=1;
        dp[level+1]=0;
        for(int i=level-1;i>=0;i--)
        {
            dp[i]=dp[i+1]+dp[i+2];
        }
        System.out.println(dp[0]);
    }
}
