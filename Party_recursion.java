import java.util.*;
public class Party_recursion
{
    static int n;
    void input()
    {
        @SuppressWarnings("resource")
        Scanner s1 = new Scanner(System.in);
        System.out.print("Enter the number of guests: ");
        n = s1.nextInt();
        
    }

    static int invite(int guests)
    {
        if(guests<=1)
        {
            return 1;
        }
            int single=invite(guests-1);
            int pair =(guests-1)*invite(guests-2);

            return single+pair;
    }

    public static void main(String args[])
    {
        Party_recursion o = new Party_recursion();
        o.input();
        System.out.println("The number of ways to call "+n+" guests to the party either single or paired is "+invite(n));
    }
}
