// Count of possible mountain ranges
import java.util.*;
public class Mountain_Ranges_Memoization
{
    int mount_range(int pairs , int dp[])
    {
        if(pairs==0 || pairs==1)
        {
            return 1;
        }
        if(dp[pairs] != -1)
        {
            return dp[pairs];
        }

        int count=0;
        for(int i=0;i<pairs;i++)
        {
            count+= (mount_range(i,dp)*mount_range(pairs-i-1,dp));
        }
        dp[pairs]=count;
        return dp[pairs];

    }
    public static void main(String args[])
    {
        Mountain_Ranges_Memoization mrm = new Mountain_Ranges_Memoization();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of pairs of up-strokes and down-strokes: ");
        int pairs= sc.nextInt();
        sc.close();

        int dp[] = new int[pairs+1];
        for(int i=0;i<=pairs;i++)
        {
            dp[i] =-1;
        }

        System.out.println("The possible number of Mountain Ranges is "+mrm.mount_range(pairs, dp));
    }
}
