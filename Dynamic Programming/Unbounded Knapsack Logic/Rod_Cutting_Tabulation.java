import java.util.*;
public class Rod_Cutting_Tabulation
{
    public static void main(String args[])
    {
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
            dp[i][0] =0;
        }
        for(int j=0;j<=rodLength;j++)
        {
            dp[rodLength][j]=0;
        }

        for(int idx=rodLength-1;idx>=0;idx--)
        {
            for(int remLen =0; remLen<=rodLength;remLen++)
            {
                int pieceLen = idx+1;
                if(pieceLen <= remLen)
                {
                    int val1=price[idx]+dp[idx][remLen-pieceLen];
                    int val2 = dp[idx+1][remLen];
                    dp[idx][remLen] = Math.max(val1,val2);
                }
                else
                {
                    dp[idx][remLen] = dp[idx+1][remLen];
                }
            }
        }

        System.out.println("The max value obtained is "+dp[0][rodLength]);
    }
}
