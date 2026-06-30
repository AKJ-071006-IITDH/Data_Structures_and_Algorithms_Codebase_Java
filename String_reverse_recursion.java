import java.util.*;
public class String_reverse_recursion
{
    static String word;
    void input()
    {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the word: ");
        word = sc.nextLine();

    }

   static void print(String wrd , int i)
   {
    if(i==wrd.length())
    {
        return;
    }
    else
    {
        print(wrd,i+1);
        System.out.print(wrd.charAt(i));
    }
   }

   public static void main(String args[])
   {
    String_reverse_recursion o = new String_reverse_recursion();
    o.input();
    print(word,0);
   }
}
