import java.util.*;
public class Mountain_Ranges_Tabulation
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of pairs of up-strokes and down-strokes: ");
        int pairs= sc.nextInt();
        sc.close();

        int dp[] = new int[pairs+1];
        dp[0] =1;
        dp[1] =1;

        for(int i=2;i<=pairs;i++)
        {
            int count=0;
            for(int j=0;j<i;j++)
            {
                count+= (dp[j]*dp[i-j-1]);
            }
            dp[i] = count;
        }

         System.out.println("The possible number of Mountain Ranges is "+dp[pairs]);
    }
}
