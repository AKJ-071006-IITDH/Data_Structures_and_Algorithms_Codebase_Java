import java.util.*;
public class PairSum_1
{
    static int size;
    static int target_sum;
    PairSum_1()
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

    int binarySearch(ArrayList<Integer> list, int left , int right, int num)
    {
        while(left<=right)
        {
            int mid = left+((right-left)/2);
            if(list.get(mid)==num)
            {
                return num;
            }
            else if(list.get(mid)<num)
            {
               left= mid+1;
            }
            else
            {
                right = mid-1;
            }
        }
        return -9999;
    }

    void findPair(ArrayList<Integer> list)
    {
        int count =0;
        for(int i=0;i<list.size();i++)
        {
            int first = list.get(i);
            int second = binarySearch(list,i+1,list.size()-1,target_sum-first);
            if(second==-9999)
            {
                continue;
            }
            else
            {
                count++;
                System.out.println("Pair "+count+": "+first+" , "+second);
            }
        }
    }

    public static void main(String args[])
    {
        PairSum_1 ps = new PairSum_1();
        ArrayList<Integer> list = new ArrayList<>();
        target_sum=0;
        ps.input(list);
        Collections.sort(list);
        ps.findPair(list);

    }
}
