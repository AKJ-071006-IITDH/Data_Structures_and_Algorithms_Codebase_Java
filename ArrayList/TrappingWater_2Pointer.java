import java.util.*;
public class TrappingWater_2Pointer
{
    int n;
    TrappingWater_2Pointer()
    {
        n=0;
    }

    @SuppressWarnings("resource")
    void input(ArrayList<Integer> Tank)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the Tank array: ");
        n = sc.nextInt();
        System.out.println("Enter the Tank array:");
        for(int i=0;i<n;i++)
        {
            Tank.add(sc.nextInt());
        }
    }

    int TotalWater(ArrayList<Integer> tank, int total_water)
    {
        int left =0, right = n-1;
        int LeftMax =0, RightMax =0;
        while(left<=right)
        {
            if (tank.get(left) < tank.get(right))
            {
                if (tank.get(left) >= LeftMax)
                {
                    LeftMax = tank.get(left);
                }
                else
                {
                    total_water += LeftMax - tank.get(left);
                }
                left++;
            }
            else
            {
                if (tank.get(right) >= RightMax)
                {
                    RightMax = tank.get(right);
                }
                else
                {
                    total_water += RightMax - tank.get(right);
                }
                right--;
            }

        }
        return total_water;
    }

    public static void main(String args[])
    {
        TrappingWater_2Pointer tw = new TrappingWater_2Pointer();
        ArrayList<Integer> Tank = new ArrayList<>();
        tw.input(Tank);

        int total_water = tw.TotalWater(Tank,0);

        System.out.println("The Total water stored is "+ total_water);


    }
}
