import java.util.*;
// Same as edit distance bus replace opearion allowed nahi hai
public class String_Conversion_Tabulation
{
    public static void main(String args[])
    {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter word 1: ");
        String word1 = sc.nextLine();
        System.out.print("Enter the word 2: ");
        String word2 = sc.nextLine();
        sc.close();

        int dp[][] = new int[word1.length()+1][word2.length()+1];

        for(int i=0;i<=word1.length();i++)
        {
            dp[i][0]=i;
        }
        for(int j=0;j<=word2.length();j++)
        {
            dp[0][j] = j;
        }

        for(int i=1;i<=word1.length();i++)
        {
            for(int j=1;j<=word2.length();j++)
            {
                if(word1.charAt(i-1) == word2.charAt(j-1))
                {
                    dp[i][j] = dp[i-1][j-1];
                }
                else
                {
                    int add = 1+dp[i][j-1];
                    int delete = 1+dp[i-1][j];
                    dp[i][j] = Math.min(add,delete);
                }
            }
        }

        System.out.println("The minimum no. of operations required to convert "+word1+" into "+word2+" is "+dp[word1.length()][word2.length()]);
    }
}
