import java.util.*;
public class ArrayList_Container
{
    static ArrayList<Integer> glass = new ArrayList<>();
    static int n;
    void input()
    {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of vertical lines:");
        n=sc.nextInt();
        System.out.println("Enter the height of the "+n+" rods");
        for(int i=1;i<=n;i++)
        {
            glass.add(sc.nextInt());
        }

    }

    static int maximum_water(ArrayList<Integer> glass,int vol)
    {
        for(int line1=0;line1<n;line1++)
        {
            for(int line2=line1+1;line2<n;line2++)
            {
                int temp_vol = (line2-line1)*Math.min(glass.get(line1),glass.get(line2));
                if(temp_vol>vol)
                {
                    vol=temp_vol;
                }
            }
        }
        
        return vol;
    } 

    public static void main(String args[])
    {
        ArrayList_Container o = new ArrayList_Container();
        o.input();
        System.out.println(glass);

        int max=maximum_water(glass,0);

        System.out.println("The maximum volume of water = "+max);

    }
}