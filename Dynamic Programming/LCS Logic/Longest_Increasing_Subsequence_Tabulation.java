import java.util.*;
public class Longest_Increasing_Subsequence_Tabulation
{
    void merge(int arr[], int start, int mid , int end)
    {
        int idx1=start; int idx2=mid+1;int idx_m=0;
        int merged[] = new int[end-start+1];

        while(idx1<=mid && idx2<=end)
        {
            if(arr[idx1]<=arr[idx2])
            {
                merged[idx_m++] = arr[idx1++];
            }
            else
            {
                merged[idx_m++] = arr[idx2++];
            }
        }

        while(idx1<=mid)
        {
            merged[idx_m++] = arr[idx1++];
        }
        while(idx2<=end)
        {
            merged[idx_m++] = arr[idx2++];
        }

        for(int i=0,j=start; i<idx_m;i++,j++)
        {
            arr[j]= merged[i];
        }
    }

    void merge_sort(int arr[],int start, int end)
    {
        if(start<end)
        {
            int mid= start+(end-start)/2;
            merge_sort(arr,start,mid);
            merge_sort(arr,mid+1,end);

            merge(arr,start,mid,end);
        }
    }

    public static void main(String args[])
    {
        Longest_Increasing_Subsequence_Tabulation list = new Longest_Increasing_Subsequence_Tabulation();
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        int size;
        System.out.print("Enter the size of the array: ");
        size=sc.nextInt();

        int arr1[]= new int[size];
        int arr2[] = new int[size];
        System.out.println("Enter the elements:");
        for(int i=0;i<size;i++)
        {
            arr1[i] =arr2[i]= sc.nextInt();
        }

        Set<Integer> set = new HashSet<>();
        for (int num : arr2)
        {
            set.add(num);
        }

        int u_arr[] = new int[set.size()];
        int idx = 0;
        for (int num : set)
        {
            u_arr[idx++] = num;
        }
        list.merge_sort(u_arr, 0, u_arr.length-1);

        int dp[][] = new int[arr1.length+1][u_arr.length+1];

        for(int i=0;i<=arr1.length;i++)
        {
            dp[i][u_arr.length] = 0;
        }
        for(int j=0;j<=u_arr.length;j++)
        {
            dp[arr1.length][j] =0;
        }

        for(int idx1=arr1.length-1;idx1>=0;idx1--)
        {
            for(int idx2=u_arr.length-1;idx2>=0;idx2--)
            {
                if(arr1[idx1] == u_arr[idx2])
                {
                    dp[idx1][idx2] = 1+dp[idx1+1][idx2+1];
                }
                else
                {
                    dp[idx1][idx2] = Math.max(dp[idx1+1][idx2],dp[idx1][idx2+1]);
                }
            }
        }

        System.out.println("The Longest Increasing Subsequence is "+dp[0][0]);
    }
}
