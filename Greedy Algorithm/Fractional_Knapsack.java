import java.util.*;
//Greedy Approach: weight is minimum and Value is maximum
//Thus sort the items in the ratio of value:weight
public class Fractional_Knapsack
{

    void Fill_Kanpsack(double ratio[][], int num, double knap_cap)
    {
        double curr_wt=0, curr_val=0;
        for(int i=num-1;i>=0;i--)
        {
            if(curr_wt>=knap_cap)
            {
                break;
            }
            double rem_wt = knap_cap-curr_wt;
            if(ratio[i][1]<=rem_wt)
            {
                curr_wt+= ratio[i][1];
                curr_val += ratio[i][2];
            }
            else
            {
                curr_wt = knap_cap;
                curr_val += ratio[i][3]*rem_wt;
            }
        }
        System.out.println("The maximum value of Fully filled Knapsack is "+curr_val);
    }


    public static void main(String args[])
    {
        Fractional_Knapsack fk = new Fractional_Knapsack();
        Scanner sc = new Scanner(System.in);

        int num;
        System.out.print("Enter the number of Items: ");
        num = sc.nextInt();

        double weight[] = new double[num];
        double value[] = new double[num];

        for(int i=0;i<num;i++)
        {
            System.out.print("Item "+(i+1)+":\nWeight(in kg) : ");
            weight[i] = sc.nextDouble();
            System.out.print("Value (in Rupees): ");
            value[i] = sc.nextDouble();
            System.out.println();
        }
        System.out.print("Enter the weight capacity of the Knapsack: ");
        double knap_cap = sc.nextDouble();
        sc.close();

        double ratio[][] = new double[num][4];

        for(int i=0;i<num;i++)
        {
            ratio[i][0] = i;
            ratio[i][1] = weight[i];
            ratio[i][2] = value[i];
            ratio[i][3] = ((double)value[i])/weight[i];
        }

        //lambda function
        Arrays.sort(ratio,Comparator.comparingDouble(o -> o[3]));

        fk.Fill_Kanpsack(ratio,num,knap_cap);

    }
}
