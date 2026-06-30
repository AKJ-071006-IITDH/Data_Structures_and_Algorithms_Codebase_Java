import java.util.Scanner;

public class Coin_Change_Memoization
{

    int find_ways(int coins[],int change,int dp[][],int idx)
    {
        if(idx==coins.length || change==0)
        {
            if(change==0)
            {
                return 1;
            }
            return 0;
        }

        if(dp[idx][change] != -1)
        {
            return dp[idx][change];
        }

        if(coins[idx]<=change)
        {
            int way1 = find_ways(coins,change-coins[idx],dp,idx);
            int way2 = find_ways(coins,change,dp,idx+1);
            dp[idx][change]= way1+way2;
            return dp[idx][change];
        }
        dp[idx][change]= find_ways(coins,change,dp,idx+1);
        return dp[idx][change];
    }
    public static void main(String args[])
    {
        Coin_Change_Memoization ccm = new Coin_Change_Memoization();
        Scanner s1 = new Scanner(System.in);
        System.out.print("Enter the number of coins you have: ");
        int size = s1.nextInt();

        int coins[] = new int[size];
        System.out.println("Enter the coins: ");
        for(int i=0;i<size;i++)
        {
            coins[i] = s1.nextInt();
        }
        System.out.print("Enter the change: ");
        int change = s1.nextInt();
        s1.close();

        int dp[][] = new int[size+1][change+1];

        for(int i=0;i<=size;i++)
        {
            for(int j=0;j<=change;j++)
            {
                dp[i][j] =-1;
            }
        }

        System.out.println("The total number of ways to get the change is "+ccm.find_ways(coins, change,dp, 0));
    }
}
