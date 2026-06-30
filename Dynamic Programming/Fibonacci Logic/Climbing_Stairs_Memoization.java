import java.util.*;
//Time Complexity : O(n)
public class Climbing_Stairs_Memoization // Fibonacci Approach Memoization
{
    static int count_num_ways(int curr_level[],int curr_lvl,int final_lvl)
    {
        if(curr_lvl==final_lvl)
        {
            return 1;
        }
        if(curr_lvl>final_lvl)
        {
            return 0;
        }
        if(curr_level[curr_lvl] != -1)
        {
            return curr_level[curr_lvl];
        }

        curr_level[curr_lvl]= count_num_ways(curr_level,curr_lvl+1, final_lvl)+count_num_ways(curr_level,curr_lvl+2, final_lvl);
        return curr_level[curr_lvl];
    }
    public static void main(String args[])
    {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        int level=sc.nextInt();
        int curr_level[] = new int[level+2];

        for(int i=0;i<level+2;i++)
        {
            curr_level[i] = -1;
        }

        System.out.println(count_num_ways(curr_level,0,level));
    }
}
