import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class PairSum_1_2Pointer
{
   static int size;
    static int target_sum;
    PairSum_1_2Pointer()
    {
        size=0;
    }

    void input(ArrayList<Integer> list)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the list : ");
        size = sc.nextInt();
        System.out.println("Enter the List of numbers");
        for(int i=0;i<size;i++)
        {
            list.add(sc.nextInt());
        }
        System.out.print("Enter the target sum: ");
        target_sum=sc.nextInt();
        sc.close();
    }
    void findPair(ArrayList<Integer> list)
    {
        int count=0;
        int left =0, right =list.size()-1;
        while(left<right)
        {
            int temp_sum = list.get(left)+list.get(right);
            if(temp_sum==target_sum)
            {
                count++;
                System.out.println("Pair "+count+": "+list.get(left)+" , "+list.get(right));
                left++; right--;
            }
            else if(temp_sum < target_sum)
            {
                left++;
            }
            else
            {
                right--;
            }
        }
    }
    public static void main(String args[])
    {
        PairSum_1_2Pointer ps = new PairSum_1_2Pointer();
        ArrayList<Integer> list = new ArrayList<>();
        target_sum=0;
        ps.input(list);
        Collections.sort(list);
        ps.findPair(list);

    } 
}
