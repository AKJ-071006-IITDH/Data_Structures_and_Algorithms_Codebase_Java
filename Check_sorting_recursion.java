import java.util.*;
public class Check_sorting_recursion
{
    static int size; static int arr[];
    void input()
    {
        @SuppressWarnings("resource")
        Scanner s1 = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        size = s1.nextInt();
        arr = new int[size];

        System.out.println("Enter your array:");
        for(int i=0;i<size;i++)
        {
            arr[i]=s1.nextInt();
        }

    }

    public static int check(int i)
    {
        if(i==(size-1))
        {
            return -1;
        }
        else if(arr[i]<arr[i+1])
        {
            return check(i+1);
        }
        else
        {
            return i;
        }
    }

    public static void main(String args[])
    {
        Check_sorting_recursion o = new Check_sorting_recursion();
        o.input();

        for(int i=0;i<size;i++)
        {
            System.out.print(arr[i]+"\t");
        }
        System.out.println();

        int out = check(0);
        if(out==-1)
        {
            System.out.println("The array is sorted");
        }
        else
        {
            System.out.println("The array is not sorted\nThe error is at index "+out);
        }
    }
}
