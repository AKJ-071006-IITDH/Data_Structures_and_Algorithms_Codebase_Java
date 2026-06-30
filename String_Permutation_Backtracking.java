import java.util.*;
public class String_Permutation_Backtracking
{
    static String str,per_str="";
    void input()
    {
        @SuppressWarnings("resource")
        Scanner s1 = new Scanner(System.in);
        System.out.print("Enter the string: ");
        str = s1.nextLine();
        
    }

    static void permutations(String str , String per_str,int ind)
    {
        if(str.length()==0)
        {
            System.out.println(per_str);
            return;
        }
        if(ind<str.length())
        {
            char curr_ch = str.charAt(ind);
            String new_str = str.substring(0,ind)+str.substring(ind+1);
            permutations(new_str,per_str+curr_ch,0);

            permutations(str,per_str,ind+1);//backtracking
        }
    }

    public static void main(String args[])
    {
        String_Permutation_Backtracking o = new String_Permutation_Backtracking();
        o.input();

        permutations(str,per_str,0);
    }
}
