import java.util.*;
//Time Complexity : O(2^n)
public class Climbing_Stairs_Recursion // Fibonacci Approach Recursion
{
    static int count_num_ways(int curr_lvl,int final_lvl)
    {
        if(curr_lvl==final_lvl)
        {
            return 1;
        }
        if(curr_lvl>final_lvl)
        {
            return 0;
        }
        return count_num_ways(curr_lvl+1, final_lvl)+count_num_ways(curr_lvl+2, final_lvl);
    }
    public static void main(String args[])
    {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        int level=sc.nextInt();

        System.out.println(count_num_ways(0,level));
    }
}

