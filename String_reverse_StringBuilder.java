import java.util.*;

public class String_reverse_StringBuilder
{
    public static void main(String args[])
    {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string:");
        String inp = sc.nextLine();
        StringBuilder str = new StringBuilder(inp);

        for(int i=0;i< str.length()/2;i++)
        {
            int front = i;
            int back = str.length()-1-i;

            char frontChar = str.charAt(front);
            char backChar =str.charAt(back);

            str.setCharAt(front,backChar);
            str.setCharAt(back,frontChar);

        }

        System.out.println(str);

    }

}