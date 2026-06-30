import java.util.*;
public class LCS_Memoization
{
    int find_lcs_len(String s1 , String s2,int idx1, int idx2,int dp[][])
    {
        if(idx1==-1 || idx2==-1)
        {
            return 0;
        }
        if(dp[idx1][idx2] != -1)
        {
            return dp[idx1][idx2];
        }
        if(s1.charAt(idx1)==s2.charAt(idx2))
        {
            dp[idx1][idx2]= 1+find_lcs_len(s1, s2, idx1-1, idx2-1,dp);
        }
        else
        {
            dp[idx1][idx2]= Math.max(find_lcs_len(s1, s2, idx1-1, idx2,dp),find_lcs_len(s1, s2, idx1, idx2-1,dp));
        }
        return dp[idx1][idx2];
    }
    public static void main(String args[])
    {
        LCS_Memoization lcsm = new LCS_Memoization();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first string: ");
        String s1 = sc.nextLine();
        System.out.print("Enter the second string: ");
        String s2 = sc.nextLine();
        sc.close();
        int dp[][] = new int[s1.length()][s2.length()];

        for(int i=0;i<=s1.length();i++)
        {
            for(int j=0;j<=s2.length();j++)
            {
                dp[i][j] =-1;
            }
        }

        System.out.println("The length of Longest Common Subsequence is "+lcsm.find_lcs_len(s1, s2, s1.length()-1, s2.length()-1,dp));
    }
}
