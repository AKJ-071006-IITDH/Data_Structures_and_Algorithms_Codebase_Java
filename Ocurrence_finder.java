import java.util.*;
public class Ocurrence_finder 
{
    static String sen;
    static String sen_rev= "";
    static char charac;
    @SuppressWarnings("resource")
    void input()
    {
        Scanner s1 = new Scanner(System.in);
        //Scanner s2 = new Scanner(System.in);
        System.out.print("Enter the sentence: ");
        sen = s1.nextLine();
        sen = sen.toLowerCase();
        System.out.print("Enter the character whose occurence you want to find:");
        charac=s1.next().charAt(0);
        charac = Character.toLowerCase(charac);

    }

    void reverse(String sen)
    {
        for(int i=sen.length()-1;i>=0;i--)
        {
            sen_rev+=sen.charAt(i);
        }
    }

    

    static int occurence(String sen, int i ,char ch, int cnt)
    {
        if(i==sen.length())
        {
            return cnt ;
        }
        else if(sen.charAt(i)==ch)
        {
            return occurence(sen,i+1,ch,cnt+1);
        }
        else
        {
            return occurence(sen,i+1,ch,cnt);
        }

    }

    static int first_last_occurence(String sen , int i,char ch)
    {
        if(i==sen.length())
        {
            return -1;
        }
        else if(ch==sen.charAt(i))
        {
            return i;
        }
        else
        {
            return first_last_occurence(sen,i+1,ch);
        }
    }

    public static void main(String args[])
    {
        Ocurrence_finder o = new Ocurrence_finder();
        o.input();
        o.reverse(sen);
        System.out.println("The count of "+charac+" in the sentence = "+occurence(sen,0,charac,0));

        int occur = first_last_occurence(sen,0,charac);
        if(occur== -1)
        {
            System.out.println("The charcter does not occur in the the given string");
        }
        else
        {
            System.out.println("The first occurence of your given character occurs at "+occur);
        }

        occur = first_last_occurence(sen_rev,0,charac);
        if(occur== -1)
        {
            System.out.println("The charcter does not occur in the the given string");
        }
        else
        {
            System.out.println("The last occurence of your given character occurs at "+(sen.length()-occur));
        }
        
    }
    
}
