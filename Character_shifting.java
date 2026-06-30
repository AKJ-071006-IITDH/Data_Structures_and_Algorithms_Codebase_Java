import java.util.*;
public class Character_shifting
{
    static String word;
    static char ch;
    void input()
    {
        @SuppressWarnings("resource")
        Scanner s1 = new Scanner(System.in);
        System.out.print("Enter the word: ");
        word =s1.nextLine();
        System.out.print("Enter the character you want to shift: ");
        ch = s1.next().charAt(0);
    }

    static void shift_last(StringBuilder str , char c,int start ,int end)
    {
        if(start>=end)
        {
            return;
        }
        else if(str.charAt(start)==c)
        {
            char temp =str.charAt(end);
            str.setCharAt(end,c);
            str.setCharAt(start,temp);
            shift_last(str,c,start+1,end-1);
        }
        else
        {
            shift_last(str,c,start+1,end);
        }

    }

    public static void main(String args[])
    {
        Character_shifting o = new Character_shifting();
        o.input();
        StringBuilder str = new StringBuilder(word);

        shift_last(str,ch,0,str.length()-1);

        System.out.println("Modfified string : "+str);

    }
}
