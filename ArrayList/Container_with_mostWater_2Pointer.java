import java.util.*;
public class Container_with_mostWater_2Pointer
{
    int n;

    Container_with_mostWater_2Pointer()
    {
        n=0;
    }

    @SuppressWarnings("resource")
    void input(ArrayList<Integer> lines)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the Height array: ");
        n = sc.nextInt();
        System.out.println("Enter the height array:");
        for(int i=0;i<n;i++)
        {
            lines.add(sc.nextInt());
        }
    }

    int max_vol(ArrayList<Integer> height, int max)
    {
        int left = 0, right = n-1;
        while(left<=right)
        {
            int min_height = Math.min(height.get(left),height.get(right));
            int temp_vol = min_height*(right-left);
            if(temp_vol > max)
            {
                max = temp_vol;
            }
            if(height.get(left)<height.get(right))
            {
                left++;
            }
            else
            {
                right--;
            }
        }
        return max;
    }

    public static void main(String args[])
    {
        Container_with_mostWater_2Pointer o1 = new Container_with_mostWater_2Pointer();
        ArrayList<Integer> container = new ArrayList<>();
        o1.input(container);
        int max_vol = o1.max_vol(container,0);
        System.out.println("The max volume of water is "+max_vol);
    }
}
