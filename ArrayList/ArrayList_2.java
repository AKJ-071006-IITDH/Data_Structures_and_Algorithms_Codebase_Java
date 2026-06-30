import java.util.*;
public class ArrayList_2
{

    public static void main(String args[])
    {
        ArrayList<Integer> list = new ArrayList<>();
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<10;i++)
        {
           list.add(sc.nextInt());
        }

        System.out.println(list);

        Collections.sort(list);
        //Collections is a class and Collection is an interface

        System.out.println(list);
        System.out.println(list.size());
    }
}
