import java.util.*;
// LIS = Longest Common Sorted Unique Subsequence
public class Longest_Increasing_Subsequence_Memoization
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
    int max_LIS(int arr1[],int arr2[],int idx1,int idx2, int dp[][])
    {
        if(idx1==arr1.length || idx2==arr2.length)
        {
            return 0;
        }

        if(dp[idx1][idx2] != -1)
        {
            return dp[idx1][idx2];
        }
        if(arr1[idx1]==arr2[idx2])
        {
            dp[idx1][idx2]= 1+max_LIS(arr1,arr2,idx1+1,idx2+1,dp);
        }
        else
        {
            dp[idx1][idx2]= Math.max(max_LIS(arr1,arr2,idx1+1,idx2,dp), max_LIS(arr1,arr2,idx1,idx2+1,dp));
        }
        return dp[idx1][idx2];
    }

    public static void main(String args[])
    {
        Longest_Increasing_Subsequence_Memoization lism = new Longest_Increasing_Subsequence_Memoization();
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

        int dp[][] = new int[arr1.length][u_arr.length];
        for(int i=0;i<arr1.length;i++)
        {
            for(int j=0;j<u_arr.length;j++)
            {
                dp[i][j] =-1;
            }
        }
        lism.merge_sort(u_arr, 0, u_arr.length-1);
        sc.close();


        System.out.println("The longest increasing subsequence is "+lism.max_LIS(arr1,u_arr, 0, 0,dp));

    }
}
