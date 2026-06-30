import java.util.*;
public class Target_Sum_Recursion
{
    void subset(int set[],int idx,int sub_set[],int sub_idx,int target)
    {
        if(idx == set.length || target==0)
        {
            if(target==0)
            {
                for(int i=0;i<sub_idx;i++)
                {
                    System.out.print(sub_set[i]+"  ");
                }
                System.out.println();
            }
            return;
        }

        subset(set,idx+1,sub_set,sub_idx,target);
        if(set[idx]<=target)
        {
            sub_set[sub_idx]=set[idx];
            subset(set,idx+1,sub_set,sub_idx+1,target-set[idx]);
        }
    }


    public static void main(String args[])
    {
        Target_Sum_Recursion tsr = new Target_Sum_Recursion();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();
        int arr[] = new int[size];
        int sub_arr[] = new int[size];

        System.out.println("Enter the array: ");
        for(int i=0;i<size;i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the Target Sum: ");
        int target = sc.nextInt();
        sc.close();
        tsr.subset(arr, 0, sub_arr, 0, target);

    }    
}
