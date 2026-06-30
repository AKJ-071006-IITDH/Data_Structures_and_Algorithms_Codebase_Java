import java.util.*;
public class Coin_Change_Tabulation
{
    public static void main(String args[])
    {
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
            dp[i][0] =1;
        }
        for(int j=1;j<=change;j++)
        {
            dp[size][j] =0;
        }

        for(int idx=size-1;idx>=0;idx--)
        {
            for(int rem_change =0;rem_change<=change;rem_change++)
            {
                if(coins[idx]<=rem_change)
                {
                    dp[idx][rem_change] = dp[idx][rem_change-coins[idx]]+dp[idx+1][rem_change];
                }
                else
                {
                    dp[idx][rem_change] = dp[idx+1][rem_change];
                }
            }
        }

        System.out.println("The no. of ways of getting the change is "+dp[0][change]);
    }
}
