import java.util.*;
public class Quick_sort
{
    static int size;
    static int arr[];
    void input()
    {
        @SuppressWarnings("resource")
        Scanner s1 = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        size = s1.nextInt();
        arr = new int[size];
        System.out.println("Enter the unsorted array:");
        for(int i=0;i<size;i++)
        {
            arr[i]=s1.nextInt();
        }

        System.out.println("The unsorted array:");
        print(arr);
    }

    static void print(int arr[])
    {
        for(int i=0;i<size;i++)
        {
            System.out.print(arr[i]+"\t");
        }
        System.out.println("");
    }

    static int partition(int arr[],int low,int high)
    {
        int i=low-1;
        int pivot =arr[high];
        for(int j=low;j<high;j++)
        {
            if(arr[j]<=pivot)
            {
                i++;
                int temp = arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        i++;
        int temp = arr[i];
        arr[i]=arr[high];
        arr[high]=temp;
        return i;//pivot index
    }

    static void quick_sort(int arr[],int low,int high)
    {
        if(low<high)
        {
            int pivot=partition(arr,low,high);

            quick_sort(arr,low,pivot-1);

            quick_sort(arr,pivot+1,high);
        }
        

    }


    public static void main(String args[])
    {
        Quick_sort o = new Quick_sort();
        o.input();
        quick_sort(arr,0,size-1);
        System.out.println("The sorted array:");
        print(arr);
    }
}
