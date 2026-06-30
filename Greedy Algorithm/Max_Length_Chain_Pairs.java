import java.util.*;
//Greedy Approach : Same as Activity problem
public class Max_Length_Chain_Pairs
{

    void findChains(int chains[][], int num)
    {
        int chain[] = new int[num];
        int num_pair =0;

        chain[0]=chains[0][0];
        int last_second = chains[0][2];
        num_pair++;

        for(int i=1;i<num;i++)
        {
            if(chains[i][1]>last_second)
            {
                chain[num_pair++] = chains[i][0];
                last_second = chains[i][2];
            }
        }

        System.out.println("The maximum length of the chain is "+num_pair);
        for(int i=0;i<num_pair;i++)
        {
            System.out.print("Pair "+(chain[i]+1)+"\t");

        }
    }
    public static void main(String args[])
    {
        Max_Length_Chain_Pairs mlcp = new Max_Length_Chain_Pairs();
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.print("Enter the number of pairs: ");
        num = sc.nextInt();
        int pair_first[] = new int[num];
        int pair_second[] = new int[num];

        System.out.println("Enter the pairs in the form (a,b):");
        for(int i=0;i<num;i++)
        {
            System.out.print("Pair "+(i+1)+":\n");
            pair_first[i] = sc.nextInt();
            pair_second[i] = sc.nextInt();
            System.out.println();
        }
        sc.close();

        int chain[][] = new int[num][3];
        for(int i=0;i<num;i++)
        {
            chain[i][0] = i;
            chain[i][1] = pair_first[i];
            chain[i][2] = pair_second[i];
        }

        Arrays.sort(chain, Comparator.comparingDouble(o -> o[2]));

        mlcp.findChains(chain,num);
    }
}
