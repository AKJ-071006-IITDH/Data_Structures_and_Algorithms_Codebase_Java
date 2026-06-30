import java.util.*;
public class Catalan_Number_Memoization
{
    int catalan(int num, int dp[])
    {
        if(num==0 || num==1)
        {
            return 1;
        }
        int val =0;
        if(dp[num] != -1)
        {
            return dp[num];
        }
        for(int i=0;i<num;i++)
        {
            val+= catalan(i,dp)*catalan(num-i-1,dp);
        }
        dp[num] = val;
        return dp[num];
    }
    public static void main(String args[])
    {
        Catalan_Number_Memoization cnm = new Catalan_Number_Memoization();
        Scanner sc = new Scanner(System.in);
        System.out.print("Which positon Catalan Number you want: ");
        int num = sc.nextInt();
        sc.close();

        int dp[] = new int[num+1];
        for(int i=0;i<=num;i++)
        {
            dp[i] =-1;
        }
        System.out.println(cnm.catalan(num,dp));
    }    
}
