import java.util.*;
public class Min_Arrray_Jumps_Tabulation
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size :");
        int size = sc.nextInt();

        int jumps[] = new int[size];
        System.out.println("Enter the Jump array: ");
        for(int i=0;i<size;i++)
        {
            jumps[i] = sc.nextInt();
        }
        sc.close();
        int dp[] = new int[size];
        dp[size-1] = 0;

        for(int idx=size-2;idx>=0;idx--)
        {
            if(jumps[idx] ==0)
            {
                dp[idx]=Integer.MAX_VALUE;
            }
            else
            {
                int min= Integer.MAX_VALUE;
                for(int k= idx+1; k<=idx+jumps[idx] && k<jumps.length;k++)
                {
                    min = Math.min(min, 1+dp[k]);
                }
                dp[idx]=min;
            }
        }

        System.out.println("Minimum no. of jumps required is "+dp[0]);
    }
}
