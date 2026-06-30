import java.util.*;
public class Rod_Cutting
{
    int max_val(int price[],int dp[][],int rodLength,int idx)
    {
        if(idx==price.length|| rodLength==0)
        {
            return 0;
        }
        if(dp[idx][rodLength] != -1)
        {
            return dp[idx][rodLength];
        }

        int pieceLen = idx+1;
        int val1=-1;

        if(pieceLen<=rodLength)
        {
            val1 = price[idx]+max_val(price,dp,rodLength-(idx+1),idx);
        }
        int val2 = max_val(price,dp,rodLength,idx+1);
        dp[idx][rodLength] =Math.max(val1,val2);

        return dp[idx][rodLength];
    }

    public static void main(String args[])
    {
        Rod_Cutting rcm = new Rod_Cutting();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the rod: ");
        int rodLength= sc.nextInt();
        int price[] = new int[rodLength];

        for(int i=0;i<rodLength;i++)
        {
            System.out.print("Enter the price of rod Length "+(i+1)+" :");
            price[i]=sc.nextInt();
        }

        sc.close();

        int dp[][] =new int[rodLength+1][rodLength+1];
        for(int i=0;i<=rodLength;i++)
        {
           for(int j=0;j<=rodLength;j++)
           {
              dp[i][j] = -1;
           }
        }

        System.out.println("The max value obtained is: "+rcm.max_val(price, dp, rodLength, 0));
    }
}
