import java.util.*;
//Greedy Approach is applicable for only Cannonical coin system
//Sort the currency system in descending order
public class Indian_Coins
{
    int denominations[] = {2000,500,100,50,20,10,2,1};

    void findMinNotes(int val)
    {
        int num_notes=0;
        int notes[] = new int[1000];

        for(int i=0;i<denominations.length;)
        {
            if(val==0)
            {
                break;
            }
            if(denominations[i]<=val)
            {
                val -= denominations[i];
                notes[num_notes++] = denominations[i];
            }
            else
            {
                i++;
            }
        }
        System.out.println(num_notes);

        System.out.print("Notes used: (");
        System.out.print(notes[0]);
        for(int i=1;i<num_notes;i++)
        {
            System.out.print(" + "+notes[i]);
        }
        System.out.print(")");

    }
    public static void main(String args[])
    {
        Indian_Coins ic = new Indian_Coins();
        Scanner sc= new Scanner(System.in);
        int val;
        System.out.print("Enter the value to want change for: ");
        val = sc.nextInt();
        sc.close();
        
        System.out.print("The minimum notes used for the value "+val+" = ");
        ic.findMinNotes(val);
    }
}
