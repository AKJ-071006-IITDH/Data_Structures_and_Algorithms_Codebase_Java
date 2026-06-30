import java.util.*;
//Only one disk can be transferred at one time
//Smaller disk are always kept on larger disk
public class Recursion_Tower_Hanoi 
{
    static int disks,count=0;
    void input()
    {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of Disks you have:");
        disks = sc.nextInt();

    }
    static void Tower(int n, String src , String help,String dest)
    {
        count++;
        if(n==1)
        {
            System.out.println("Transfer disk "+n+" from "+src+" to "+dest);
            return; 
        }
        Tower(n-1,src,dest,help);
        System.out.println("Transfer disk "+n+" from "+src+" to "+dest);
        Tower(n-1,help,src,dest);
    }

    public static void main(String args[])
    {
        Recursion_Tower_Hanoi o = new Recursion_Tower_Hanoi();
        o.input();
        Tower(disks,"S","H","D");
        System.out.println("Total moves required = "+count);
        

    }
    

    
}
