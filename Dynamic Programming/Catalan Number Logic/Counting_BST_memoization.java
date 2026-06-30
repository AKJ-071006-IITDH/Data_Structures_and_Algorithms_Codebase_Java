//For 3 Nodes(A<B<C)
//   A                     B                       C   
// /    \               /     \                 /     \
// 0     (B,C)2        (A)1    (C)1           (A,B)2   0

// C3 = C0*C2 + C1*C1 + C2*C0

import java.util.*;
public class Counting_BST_memoization
{
    int count_bst(int nodes, int dp[])
    {
        if(nodes==0 || nodes==1)
        {
            return 1;
        }
        if(dp[nodes] != -1)
        {
            return dp[nodes];
        }
        int count=0;
        for(int i=0;i<nodes;i++)
        {
            count+=count_bst(i,dp)*count_bst(nodes-i-1,dp);
        }
        dp[nodes]=count;
        return dp[nodes];
    }
    public static void main(String args[])
    {
        Counting_BST_memoization cbm = new Counting_BST_memoization();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of nodes: ");
        int nodes = sc.nextInt();
        sc.close();

        int dp[] = new int[nodes+1];
        for(int i=0;i<=nodes;i++)
        {
            dp[i] = -1;
        }

        System.out.println("The total number of unique BST Structures is "+cbm.count_bst(nodes,dp));
    }    
}
