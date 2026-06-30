import java.util.*;
public class Longest_Common_Substring_Tabulation
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first string: ");
        String s1 = sc.nextLine();
        System.out.print("Enter the second string: ");
        String s2 = sc.nextLine();
        sc.close();

        int dp[][] = new int[s1.length()+1][s2.length()+1];

        for(int i=0;i<=s1.length();i++)
        {
            dp[i][0]=0;
        }
        for(int j=0;j<=s2.length();j++)
        {
            dp[0][j]=0;
        }

        int maxLen=0;

        for(int idx1=1;idx1<=s1.length();idx1++)
        {
            for(int idx2=1;idx2<=s2.length();idx2++)
            {
                if(s1.charAt(idx1-1) == s2.charAt(idx2-1))
                {
                    dp[idx1][idx2] = 1+dp[idx1-1][idx2-1];
                    maxLen=Math.max(maxLen,dp[idx1][idx2]);
                }
                else
                {
                    dp[idx1][idx2]=0;
                }
            }
        }

        System.out.println("The length of longest common substring is "+maxLen);

    }
}
