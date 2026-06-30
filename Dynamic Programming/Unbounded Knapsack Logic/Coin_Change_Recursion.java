import java.util.*;
public class Coin_Change_Recursion
{
    int find_ways(int coins[],int change,int idx)
    {
        if(idx==coins.length || change==0)
        {
            if(change==0)
            {
                return 1;
            }
            return 0;
        }

        if(coins[idx]<=change)
        {
            int way1 = find_ways(coins,change-coins[idx],idx);
            int way2 = find_ways(coins,change,idx+1);
            return way1+way2;
        }
        return find_ways(coins,change,idx+1);
    }

    public static void main(String args[])
    {
        Coin_Change_Recursion ccr = new Coin_Change_Recursion();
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

        System.out.println("The total number of ways to get the change is "+ccr.find_ways(coins, change, 0));
    }
}
