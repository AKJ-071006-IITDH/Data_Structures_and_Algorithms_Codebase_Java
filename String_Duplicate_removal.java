import java.util.*;
public class String_Duplicate_removal
{
    static String wrd ;
    static StringBuilder word = new StringBuilder();
    int size;
    boolean arr[] = new boolean[26];
    void input()
    {
        for(int i=0;i<26;i++)
        {
          arr[i]=false;
        }
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string: ");
        wrd = sc.nextLine();
        wrd =wrd.toLowerCase();
        size = wrd.length();
    }

    void duplicate_remove(int i)
    {
        if(i==size)
        {
            return;
        }
        else
        {
            int ind = wrd.charAt(i)-'a';
            if(arr[ind]==false)
            {
               word.append(wrd.charAt(i));
               arr[ind]=true;
            }
            duplicate_remove(i+1);
        }
    }

    public static void main(String args[])
    {
        String_Duplicate_removal o = new String_Duplicate_removal();
        o.input();
        o.duplicate_remove(0);
        System.out.println("The modified word : "+word);

    }
}
