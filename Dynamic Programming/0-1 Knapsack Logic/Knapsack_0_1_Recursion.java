import java.util.*;
public class Knapsack_0_1_Recursion // Time Complexity: O(2^n)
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

    int max_value_knapSack(Item items[],int knap_wt,int idx)
    {
        if(idx==items.length || knap_wt==0)
        {
            return 0;
        }

        if(items[idx].wt <= knap_wt)
        {
            int val1 = items[idx].val+max_value_knapSack(items, knap_wt-items[idx].wt, idx+1);

            int val2 = max_value_knapSack(items, knap_wt,idx+1);

            return Math.max(val1,val2);
        }
        else
        {
            return max_value_knapSack(items, knap_wt, idx+1);
        }
    }



    public static void main(String args[])
    {
        Knapsack_0_1_Recursion kr = new Knapsack_0_1_Recursion();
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
        sc.close();

        System.out.println("The maximum value of Knapsack that can be achieved is "+kr.max_value_knapSack(items, knap_wt,0));
    }
}
