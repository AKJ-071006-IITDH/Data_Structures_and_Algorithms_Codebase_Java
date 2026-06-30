import java.util.*;
public class MCM_Recursion
{

    int min_cost_mtx(int arr[], int i/*Starting pt */,int j/*End pt */)
    {
        if(i==j)
        {
            return 0;
        }

        //Size of Ai matrix : arr[i-1]*arr[i]

        int set1_cost,set2_cost,com_cost,final_cost;
        int min_cost= Integer.MAX_VALUE;
        for(int k=i;k<j;k++ /*Set divider variable */)
        {
            set1_cost = min_cost_mtx(arr,i,k);// result size: arr[i-1]*arr[k]
            set2_cost = min_cost_mtx(arr,k+1,j);// result size: arr[k]*arr[j]
            com_cost = arr[i-1]*arr[k]*arr[j];

            final_cost= set1_cost+set2_cost+com_cost;

            min_cost=Math.min(min_cost,final_cost);
        }
        return min_cost;
    }

    public static void main(String args[])
    {
        MCM_Recursion mcmr = new MCM_Recursion();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no. of matrices: ");
        int num_matrix = sc.nextInt();

        int arr[] = new int[num_matrix+1];
        System.out.println("Enter the arr of sizes: ");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]= sc.nextInt();
        }
        sc.close();

        System.out.println("The min cost is "+mcmr.min_cost_mtx(arr, 1, num_matrix));
    }
}
