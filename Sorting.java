import java.util.*;
public class Sorting 
{
    static void BubbleSort(int size,int arr[],char inp2)
    {
      if(inp2=='A')
      {
        for(int i=0;i<(size-1);i++)
        {
          for(int j=0;j<(size-i-1);j++)
          {
            if(arr[j]>arr[j+1])
            {
                int temp = arr[j+1];
                arr[j+1]=arr[j];
                arr[j]=temp;
            }
            for(int k=0;k<size;k++)
              {
                 System.out.print(arr[k]+"\t");
              }
              System.out.println();
          }
        }
      }
      else
      {
        for(int i=0;i<(size-1);i++)
        {
          for(int j=0;j<(size-i-1);j++)
          {
            if(arr[j]<arr[j+1])
            {
                int temp = arr[j+1];
                arr[j+1]=arr[j];
                arr[j]=temp;
            }
            for(int k=0;k<size;k++)
              {
                 System.out.print(arr[k]+"\t");
              }
              System.out.println();

          }
        }
      }
    }

    static void SelectionSort(int size, int arr[], char inp2)
    {
        if(inp2=='A')
        {
            for(int i=0;i<(size-1);i++)
            {
                int pos =i;
                int smallest = arr[i];
                for(int j=(i+1);j<size;j++)
                {
                    if(arr[j]<smallest)
                    {
                        smallest = arr[j];
                        pos =j;
                    }
                }
                int temp = arr[i];
                arr[i]= smallest;
                arr[pos]=temp;

                for(int k=0;k<size;k++)
              {
                 System.out.print(arr[k]+"\t");
              }
              System.out.println();
            }

        }

        else
        {
            for(int i=0;i<(size-1);i++)
            {
                int pos =i;
                int largest = arr[i];
                for(int j=(i+1);j<size;j++)
                {
                    if(arr[j]>largest)
                    {
                        largest = arr[j];
                        pos =j;
                    }
                }
                int temp = arr[i];
                arr[i]= largest;
                arr[pos]=temp;

                for(int k=0;k<size;k++)
              {
                 System.out.print(arr[k]+"\t");
              }
              System.out.println();
            } 
        }

    }

    static void InsertionSort(int size, int arr[],char inp2)
    {
        if(inp2=='A')
        {
            for(int i=1;i<size;i++)
            {
              int pos = arr[i];
              int j=i-1;
              while(j>=0 && pos< arr[j])
              {
                arr[j+1]=arr[j];
                j--;
              }
              arr[j+1]=pos;
              for(int k=0;k<size;k++)
              {
                 System.out.print(arr[k]+"\t");
              }
              System.out.println();
            }
        }
        else
        {
            for(int i=1;i<size;i++)
            {
              int pos = arr[i];
              int j=i-1;
              while(j>=0 && pos> arr[j])
              {
                arr[j+1]=arr[j];
                j--;
              }
              arr[j+1]=pos;

            for(int k=0;k<size;k++)
            {
               System.out.print(arr[k]+"\t");
            }
            System.out.println();
            }
        }
        
    }

    @SuppressWarnings("resource")
    public static void main(String args[])
    {
        Scanner s2 = new Scanner(System.in);
        Scanner s3 = new Scanner(System.in);
        System.out.print("Enter the size of the array:");
        int size = s2.nextInt();
        int arr[] =  new int[size];
        System.out.println("Enter the elements of the array:");
        for(int i=0;i<size;i++)
        {
            arr[i]= s2.nextInt();
        }
        System.out.println("The array:");
        for(int i=0;i<size;i++)
        {
            System.out.print(arr[i]+"\t");
        }
        System.out.println();

        System.out.println("Choose 1 for Bubble Sort\n       2 for Selection Sort\n       3 for Insertion Sort");
        int inp1= s2.nextInt();
        System.out.println("Choose A for Ascending order and D for Descending order");
        char inp2 = s3.next().charAt(0);

        if(inp1 ==1)
        {
            BubbleSort(size,arr,inp2);
            System.out.println("The Sorted array:");
            for(int i=0;i<size;i++)
            {
               System.out.print(arr[i]+"\t");
            }
            System.out.println();

        }
        else if(inp1==2)
        {
            SelectionSort(size,arr,inp2);
            System.out.println("The Sorted array:");
            for(int i=0;i<size;i++)
            {
               System.out.print(arr[i]+"\t");
            }
            System.out.println();

        }

        else if(inp1==3)
        {
            InsertionSort(size,arr,inp2);
            System.out.println("The Sorted array:");
            for(int i=0;i<size;i++)
            {
               System.out.print(arr[i]+"\t");
            }
            System.out.println();
        }



    }
}
