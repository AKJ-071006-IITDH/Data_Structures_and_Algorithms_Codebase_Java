import java.util.*;
public class Longest_Common_Substring_Recursion
{
    int max_len_substring(String s1 , String s2 , int idx1, int idx2,int len)
    {
        if(idx1 ==-1 || idx2 ==-1)
        {
            return len;
        }
        int case1 = len;
        if(s1.charAt(idx1)==s2.charAt(idx2))
        {
            case1 = max_len_substring(s1, s2, idx1-1, idx2-1, len+1); 
        }
        
        int case2 = max_len_substring(s1, s2, idx1-1, idx2,0);
        int case3 = max_len_substring(s1, s2, idx1, idx2-1, 0);
        return Math.max(case1,Math.max(case2,case3));
    }
    public static void main(String args[])
    {
        Longest_Common_Substring_Recursion lcr = new Longest_Common_Substring_Recursion();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first string: ");
        String s1 = sc.nextLine();
        System.out.print("Enter the second string: ");
        String s2 = sc.nextLine();
        sc.close();

        System.out.println("The length of Longest Common Substring is "+lcr.max_len_substring(s1, s2, s1.length()-1, s2.length()-1,0));

    }
}
