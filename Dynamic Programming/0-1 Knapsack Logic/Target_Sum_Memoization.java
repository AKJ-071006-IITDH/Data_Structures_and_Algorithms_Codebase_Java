import java.util.*;;
public class Target_Sum_Memoization
{

    Boolean dp[][];
    boolean subset(int set[],int idx,int target)
    {
        if (target < 0)
        {
            return false;
        }

        if(idx == set.length || target==0)
        {
            if(target==0)
            {
                return true;
            }
            return false;
        }

        if(dp[idx][target] != null)
        {
            
            return dp[idx][target];
        }

        boolean exclude = subset(set,idx+1,target);
        boolean include = false;
        if(set[idx]<=target)
        {
            include = subset(set,idx+1,target-set[idx]);
        }

        dp[idx][target] = exclude||include;
        return dp[idx][target];
    }

    // void printSubsets(int arr[], int idx,int target, ArrayList<Integer> subSet)
    // {
    //     if(target==0 || idx == arr.length)
    //     {
    //         if(target==0)
    //         {
    //             System.out.println(subSet);
    //         }
    //         return;
    //     }

    //     if(idx + 1 <= arr.length && dp[idx + 1][target] != null && dp[idx + 1][target])
    //     {
    //         printSubsets(arr, idx + 1, target, new ArrayList<>(subSet));
    //     }
        
    //     if(target >= arr[idx])
    //     {
    //         if (idx + 1 <= arr.length && dp[idx + 1][target-arr[idx]] != null && dp[idx + 1][target-arr[idx]])
    //         {
    //             subSet.add(arr[idx]);
    //             printSubsets(arr, idx + 1, target - arr[idx], subSet);
    //         }
    //     }

    // }


    public static void main(String args[])
    {
        Target_Sum_Memoization tsm = new Target_Sum_Memoization();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];

        System.out.println("Enter the array: ");
        for(int i=0;i<size;i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the Target Sum: ");
        int target = sc.nextInt();
        sc.close();

        tsm.dp = new Boolean[size+1][target+1];
        for(int i=0;i<=size;i++)
        {
            for(int j=0;j<=target;j++)
            {
                tsm.dp[i][j] = null;
            }
        }

        boolean isPossible=tsm.subset(arr, 0, target);

        if(isPossible)
        {
            System.out.println("The Subsets Exists.\n");
        }
        else
        {
            System.out.println("No Subset Possible.\n");
        }

    }
}
