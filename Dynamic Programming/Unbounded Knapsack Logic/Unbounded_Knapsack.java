import java.util.*;
public class Unbounded_Knapsack
{
    public class Item
    {
        int val;
        int wt;

        Item(int val , int wt)
        {
            this.val =val;
            this.wt= wt;
        }
    }
    
    public static void main(String args[])
    {
        Unbounded_Knapsack uk = new Unbounded_Knapsack();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of Items: ");
        int size = sc.nextInt();
        
        int knap_wt;
        Item items[] = new Item[size];
        for(int i=0;i<size;i++)
        {
            System.out.println("Item "+(i+1)+":");
            System.out.print("Value: ");
            int val = sc.nextInt();
            System.out.print("Weight: ");
            int wt = sc.nextInt();
            items[i]= uk.new Item(val,wt);
            System.out.println();
        }

        System.out.print("Enter the wt capacity of the Knapsack: ");
        knap_wt = sc.nextInt();
        sc.close();

        int dp[][] = new int[size+1][knap_wt+1];

        for(int i=0;i<=size;i++)
        {
            dp[i][0] =0;
        }

        for(int j=0;j<=knap_wt;j++)
        {
            dp[size][j] =0;
        }

        for(int idx=size-1;idx>=0;idx--)
        {
            for(int rem_wt=0;rem_wt<=knap_wt;rem_wt++)
            {
                if(items[idx].wt<=rem_wt)
                {
                    dp[idx][rem_wt]= Math.max(items[idx].val+dp[idx][rem_wt-items[idx].wt],dp[idx+1][rem_wt]);
                }
                else
                {
                    dp[idx][rem_wt] = dp[idx+1][rem_wt];
                }
            }
        }

        System.out.println("The maximum value of the Knapsack is "+dp[0][knap_wt]);
    }
}
