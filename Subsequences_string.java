import java.util.*;
public class Subsequences_string
{
    static String word; 
    static String new_word="";

    void input()
    {
        @SuppressWarnings("resource")
        Scanner s1 = new Scanner(System.in);
        System.out.print("Enter the word: ");
        word = s1.nextLine();
        word = word.toLowerCase();
    }

    void subsequence(String word , String new_word,int i)
    {
        if(i==word.length())
        {
            System.out.println(new_word);
            return;
        }
        else
        {
            char current = word.charAt(i);

            subsequence(word,new_word+current,i+1);

            subsequence(word,new_word,i+1);

        }
    }
    public static void main(String args[])
    {
        Subsequences_string o = new Subsequences_string();
        o.input();
        o.subsequence(word,new_word,0);
    }
}