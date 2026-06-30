import java.util.*;
public class Catalan_Number_Tabulation
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Which positon Catalan Number you want: ");
        int num = sc.nextInt();
        sc.close();

        int dp[] = new int[num+1];
        dp[0]=1;
        dp[1]=1;

        for(int i=2;i<=num;i++)
        {
            int val=0;
            for(int j=0;j<i;j++)
            {
                val+=dp[j]*dp[i-j-1];
            }
            dp[i] = val;
        }

        System.out.println(dp[num]);
    }
}
