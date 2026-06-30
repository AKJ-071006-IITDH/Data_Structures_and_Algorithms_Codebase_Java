import java.util.Scanner;

public class Knapsack_0_1_Tabulation //Time Complexity: O(n*knap_wt)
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

    public static void main(String args[])
    {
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

        int dp[][] = new int[size+1][knap_wt+1];
        // dp[idx][wt] stores the maximum value achievable
        // by considering items from index idx to size - 1 (i.e., remaining items)
        // when the current remaining knapsack capacity is exactly wt.

        sc.close();
        for(int i=0;i<size+1;i++)
        {
            dp[i][0] =0;
        }

        for(int j=0;j<knap_wt+1;j++)
        {
            dp[size][j]=0;
        }

        for(int idx=size-1;idx>=0;idx--)
        {
            for(int rem_wt= 0;rem_wt<=knap_wt;rem_wt++)
            {
                if(items[idx].wt<=rem_wt)
                {
                    int val1 = items[idx].val+ dp[idx+1][rem_wt-items[idx].wt];
                    int val2 = dp[idx+1][rem_wt];

                    dp[idx][rem_wt] = Math.max(val1,val2);
                }
                else
                {
                    dp[idx][rem_wt]= dp[idx+1][rem_wt];
                }
            }
        }

        System.out.println("The maximum value of the Knapsack is "+dp[0][knap_wt]);

    }    
}
