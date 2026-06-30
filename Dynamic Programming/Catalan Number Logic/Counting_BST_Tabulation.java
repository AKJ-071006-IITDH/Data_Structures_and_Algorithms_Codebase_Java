import java.util.*;
public class Counting_BST_Tabulation
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of nodes: ");
        int nodes = sc.nextInt();
        sc.close();

        int dp[] = new int[nodes+1];
        dp[0]=1;
        dp[1] =1;

        for(int i=2;i<=nodes;i++)
        {
            int count=0;
            for(int j=0;j<i;j++)
            {
                count+= (dp[j]*dp[i-j-1]);
            }
            dp[i] = count;
        }
        System.out.println("The total number of unique BST Structures is "+dp[nodes]);
    }
}
