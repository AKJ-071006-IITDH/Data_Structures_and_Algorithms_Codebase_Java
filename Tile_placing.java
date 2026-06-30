import java.util.*;
public class Tile_placing
{
    static int n,m;
    void input()
    {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n and m");
        n = sc.nextInt();
        m=sc.nextInt();
    }

    static int place(int n,int m)
    {
        if(n==m)
        {
            return 2;
        }
        if(n<m)
        {
            return 1;//only horizontal possible
        }
        
        int vertical = place(n-m,m);//vertical placing

        int horizontal=place(n-1,m);//horizontal placing

        return vertical+horizontal;
    }

    public static void main(String args[])
    {
        Tile_placing o = new Tile_placing();
        o.input();

        int count = place(n,m);
        System.out.println("The total ways of placing tile of size 1*"+m+" onto a floor of size "+n+"*"+m+" is "+count);

    }
}
