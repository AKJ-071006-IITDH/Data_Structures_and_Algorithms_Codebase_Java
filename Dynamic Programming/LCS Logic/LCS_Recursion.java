import java.util.*;
public class LCS_Recursion
{
    int find_lcs_len(String s1 , String s2,int idx1, int idx2)
    {
        if(idx1==-1 || idx2==-1)
        {
            return 0;
        }
        if(s1.charAt(idx1)==s2.charAt(idx2))
        {
            return 1+find_lcs_len(s1, s2, idx1-1, idx2-1);
        }
        else
        {
            return Math.max(find_lcs_len(s1, s2, idx1-1, idx2),find_lcs_len(s1, s2, idx1, idx2-1));
        }
    }
    public static void main(String args[])
    {
        LCS_Recursion lcsr = new LCS_Recursion();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first string: ");
        String s1 = sc.nextLine();
        System.out.print("Enter the second string: ");
        String s2 = sc.nextLine();
        sc.close();

        System.out.println("The length of Longest Common Subsequence is "+lcsr.find_lcs_len(s1, s2, s1.length()-1, s2.length()-1));
    }    
}
