import java.util.*;
public class WilCard_Matching_Tabulation
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the text: ");
        String text= sc.nextLine();
        System.out.print("Enter the pattern: ");
        String pattern = sc.nextLine();
        sc.close();

        boolean dp[][] = new boolean[text.length()+1][pattern.length()+1];

        dp[0][0]=true;
        for(int i=1;i<=text.length();i++)
        {
            dp[i][0]=false;
        }

        for(int j=1;j<=pattern.length();j++)
        {
            if(pattern.charAt(j-1)=='*')
            {
                dp[0][j]=dp[0][j-1];
            }
            else
            {
                dp[0][j] = false;
            }
        }


        for(int i=1;i<=text.length();i++)
        {
            for(int j=1;j<=pattern.length();j++)
            {
                if(text.charAt(i-1)==pattern.charAt(j-1) || pattern.charAt(j-1) =='?')
                {
                    dp[i][j]=dp[i-1][j-1];
                }
                else if(pattern.charAt(j-1)=='*')
                {
                    boolean ignore= dp[i][j-1];
                    boolean match = dp[i-1][j];

                    dp[i][j] = ignore||match;
                }
            }
        }

        System.out.println((dp[text.length()][pattern.length()])?"Matched":"Not Matched");


    }
}
