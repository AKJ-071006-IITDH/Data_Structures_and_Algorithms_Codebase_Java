import java.util.Scanner;

public class Knapsack_0_1_Memoization // Time Complexity: O(n*knap_wt)
{
    public static class Item
    {
        int val;
        int wt;

        Item(int val , int wt)
        {
            this.val = val;
            this.wt = wt;
        }
    }

    int max_value_knapSack(Item items[],int dp[][],int knap_wt,int idx)
    {
        if(idx==items.length || knap_wt==0)
        {
            return 0;
        }

        if(dp[idx][knap_wt] != -1)
        {
            return dp[idx][knap_wt];
        }

        if(items[idx].wt <= knap_wt)
        {
            int val1 = items[idx].val+max_value_knapSack(items,dp, knap_wt-items[idx].wt, idx+1);

            int val2 = max_value_knapSack(items, dp,knap_wt,idx+1);

            dp[idx][knap_wt]=Math.max(val1,val2);
        }
        else
        {
            dp[idx][knap_wt]= max_value_knapSack(items,dp,knap_wt, idx+1);
        }
        return dp[idx][knap_wt];
    }



    public static void main(String args[])
    {
        Knapsack_0_1_Memoization km = new Knapsack_0_1_Memoization();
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
            items[i]= new Item(val,wt);
            System.out.println();
        }

        System.out.print("Enter the wt capacity of the Knapsack: ");
        knap_wt = sc.nextInt();

        int dp[][] = new int[size][knap_wt+1];
        // dp[idx][wt] stores the maximum value achievable
        // by considering items from index idx to size - 1 (i.e., remaining items)
        // when the current remaining knapsack capacity is exactly wt.
        for(int i=0;i<size;i++)
        {
            for(int j=0;j<knap_wt+1;j++)
            {
                dp[i][j] = -1;
            }
        }

        sc.close();

        System.out.println("The maximum value of Knapsack that can be achieved is "+km.max_value_knapSack(items,dp,knap_wt,0));
    }
}
