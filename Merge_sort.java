import java.util.*;
public class Merge_sort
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

    static void divide(int arr[],int start,int end)
    {
        if(start>=end)
        {
            return;
        }
        int mid = start+(end-start)/2;

        divide(arr,start,mid);
        divide(arr,mid+1,end);

        conquer(arr,start,mid,end);
    }

    static void conquer(int arr[],int start,int mid,int end)
    {
        int merge[]=new int[end-start+1];

        int ind1=start;
        int ind2=mid+1;

        int ind_m=0;

        while(ind1<=mid && ind2<=end)
        {
            if(arr[ind1]<=arr[ind2])
            {
                merge[ind_m]=arr[ind1];
                ind_m++; ind1++;
            }
            else
            {
                merge[ind_m]=arr[ind2];
                ind_m++; ind2++;
            }
        }

        while(ind1<=mid)
        {
            merge[ind_m]=arr[ind1];
            ind_m++; ind1++;
        }

        while(ind2<=end)
        {
            merge[ind_m]=arr[ind2];
            ind_m++; ind2++;
        }

        for(int i=0,j=start;i<merge.length;i++,j++)
        {
            arr[j]=merge[i];
        }
    }

    static void merge_sort(int arr[],int start,int end)
    {
        divide(arr,start,end);
    }

    public static void main(String args[])
    {
        Merge_sort o = new Merge_sort();
        o.input();
        merge_sort(arr,0,size-1);
        System.out.println("The sorted array:");
        print(arr);
    }
}
