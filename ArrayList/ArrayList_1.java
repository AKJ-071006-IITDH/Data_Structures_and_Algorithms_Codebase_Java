import java.util.*;//import java.util.ArrayList;
public class ArrayList_1
{
    public static void main(String args[])
    {
        ArrayList<Integer> list1= new ArrayList<>();
        // ArrayList<Type of data> name_of_arraylist = new ArrayList<>();
        //Same Object creation ke syntax jaisa
        //ArrayList JAVA Collection Framework ka part hai

        //Java Collection framework kuch classes aur
        //kuch interfaces ka collection hota hai
        //jiske madad se hm bohot saare in_built 
        //data structure ko use kar sakte hai , bina unhe scratch se banaye hue
        // 
        @SuppressWarnings("unused")
        ArrayList<Boolean> list2 = new ArrayList<>();
        @SuppressWarnings("unused")
        ArrayList<String> list3 = new ArrayList<>();

        list1.add(1);//element ko add karne ke liye arraylist_name.add(data);
        list1.add(2);//Time complexity O(1)
        list1.add(3);

        System.out.println(list1);

        int data =list1.get(2);//arraylist_name.get(index)
        //Time complexity O(1)

        System.out.println(data);

        list1.remove(1);//arraylist_name.remove(index)
        //Time complexity =O(n)

        System.out.println(list1);

        list1.set(1,10);//arraylist_name.set(index,data)
        //Time Complexity =O(n)

        System.out.println(list1);

        System.out.println(list1.contains(1));

        System.out.println(list1.contains(2));

        list1.add(2,9);// Time complexity = O(n)

        System.out.println(list1);
         

        System.out.println(list1.size());

        for(int i=0;i<list1.size();i++)
        {
            System.out.print(list1.get(i)+"\t");
        }
    }
}
