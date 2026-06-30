import java.util.*;
//Greedy Approach: Sort both the arrays
public class Min_Absolute_Diff_Pairs
{
    void merge(int arr[],int start, int mid, int end)
    {
        int ind_1 =start, ind_2 = mid+1,ind_m =0;
        int merge_arr[] = new int[end-start+1];
        while(ind_1<=mid && ind_2<=end)
        {
            if(arr[ind_1]<=arr[ind_2])
            {
                merge_arr[ind_m++]= arr[ind_1++];
            }
            else
            {
                merge_arr[ind_m++] = arr[ind_2++];
            }
        }
        while(ind_1<=mid)
        {
            merge_arr[ind_m++] = arr[ind_1++];
        }
        while(ind_2<=end)
        {
            merge_arr[ind_m++] = arr[ind_2++];
        }

        for(int i=0, j= start;i<ind_m;i++,j++)
        {
            arr[j] = merge_arr[i];
        }
    }
    void merge_Sort(int arr[], int start, int end)
    {
        if(start<end)
        {
            int mid = start+((end-start)/2) ;
            merge_Sort(arr,start,mid);
            merge_Sort(arr,mid+1,end);
            merge(arr,start,mid,end);
        }
    }

    void min_diff(int arr1[], int arr2[])
    {
        merge_Sort(arr1,0,arr1.length-1);
        merge_Sort(arr2,0,arr2.length-1);

        int abs_diff_sum =0;
        for(int i=0;i<arr1.length;i++)
        {
            abs_diff_sum += Math.abs(arr1[i]-arr2[i]);
        }
        System.out.println("The Minimum sum of Absolute difference of pairs is "+abs_diff_sum);
    }
    public static void main(String args[])
    {
        Min_Absolute_Diff_Pairs madp = new Min_Absolute_Diff_Pairs();
        Scanner sc = new Scanner(System.in);
        int size;
        System.out.print("Enter the size of the array: ");
        size = sc.nextInt();
        int arr1[] = new int[size];
        int arr2[] = new int[size];

        System.out.println("Enter the First array: ");
        for(int i=0;i<size;i++)
        {
            arr1[i] = sc.nextInt();
        }

        System.out.println("Enter the Second array: ");
        for(int i=0;i<size;i++)
        {
            arr2[i] = sc.nextInt();
        }
        sc.close();
        madp.min_diff(arr1, arr2);
    }
}
