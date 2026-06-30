import java.util.*;
public class Recursion_Decimal_Binary
{
  static void convert(long num,int arr[],int i)
  {
    if(num==0)
    {
        return ;
    }
    else{
        arr[i]= (int)(num%2) ;
        i++;
        convert(num/2,arr,i);
    }

  }

  public static void main(String args[])
 {
    @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number:");
    long num = sc.nextLong();
    int size=0;
    long n =num;
    while(n!=0)
    {
        size++;
        n/=2;
    }
    int arr[]= new int[size];
    System.out.println("The binary equivalent is ");
    convert(num,arr,0);
    for(int i=(size-1);i>=0;i--)
    {
        System.out.print(arr[i]);
    }

}
}
