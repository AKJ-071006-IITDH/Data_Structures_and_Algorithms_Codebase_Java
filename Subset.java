import java.util.*;
public class Subset
{
    static int n;
    static int arr[];
    static int sub_arr[];
    static int sub_size;

    void input()
    {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array:");
        n=sc.nextInt();
        arr=new int[n];
        sub_size=(int)(Math.pow(2,n));
        sub_arr=new int[sub_size];
        for(int i=0;i<n;i++)
        {
            arr[i]=i+1;
        }
    }

    void sub(int arr[], int sub_arr[], int n, int i, int sub_size) 
    {
        // Base case: if we have processed all elements
        if (i == n) 
        {
            // Print the current subset
            for (int j = 0; j < sub_size; j++) 
            {
                System.out.print(sub_arr[j] + " ");
            }
            System.out.println();
            return;
        }
    
        // Case 1: Exclude the current element and move to the next
        sub(arr, sub_arr, n, i + 1, sub_size);
    
        // Case 2: Include the current element in the subset
        sub_arr[sub_size] = arr[i];
        sub(arr, sub_arr, n, i + 1, sub_size + 1);
    }
    
    public static void main(String args[])
    {
        Subset o = new Subset();
        o.input();
        o.sub(arr,sub_arr,n,0,0);
    }
}
