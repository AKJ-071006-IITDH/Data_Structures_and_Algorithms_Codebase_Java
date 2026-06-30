import java.util.*;
public class Minimum_Partitioning_Recursion
{

    int min_diff(int arr[],int idx,int sum1)
    {
        if(idx==arr.length || sum1==0)
        {
            return 0;
        }

        if(arr[idx]<=sum1)
        {
            int include=arr[idx]+min_diff(arr,idx+1,sum1-arr[idx]);
            int exclude=min_diff(arr,idx+1,sum1);
            return Math.max(include,exclude);
        }

        return min_diff(arr, idx+1, sum1);
    }
    public static void main(String args[])
    {
        Minimum_Partitioning_Recursion mpm = new Minimum_Partitioning_Recursion();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int size= sc.nextInt();

        int numbers[] = new int[size];
        int sum=0;
        for(int i=0;i<size;i++)
        {
            numbers[i] = sc.nextInt();
            sum+=numbers[i];
        }
        sc.close();

        int set1_sum = mpm.min_diff(numbers, 0,sum/2);
        int set2_sum = sum-set1_sum;

        System.out.println("The minimum diff is "+(set2_sum-set1_sum));
    }
}
