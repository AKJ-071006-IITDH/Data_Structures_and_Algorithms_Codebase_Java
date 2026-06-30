// C0 =1 ; C1=1
// C2 = C0.C1 + C1.C0 = 2
// C3 = C0.C2 + C1.C1 + C2.C0 =5
import java.util.*;
public class Catalan_Number_Recursion
{
    int catalan(int num)
    {
        if(num==0 || num==1)
        {
            return 1;
        }
        int val =0;
        for(int i=0;i<num;i++)
        {
            val+= catalan(i)*catalan(num-i-1);
        }
        return val;
    }
    public static void main(String args[])
    {
        Catalan_Number_Recursion cnr = new Catalan_Number_Recursion();
        Scanner sc = new Scanner(System.in);
        System.out.print("Which positon Catalan Number you want: ");
        int num = sc.nextInt();
        sc.close();
        System.out.println(cnr.catalan(num));
    }    
}
