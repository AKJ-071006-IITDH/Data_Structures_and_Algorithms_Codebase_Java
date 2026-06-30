import java.util.LinkedList; // import java.util.*;
public class LinkedList_JCF
{
    public static void main(String args[])
    {
        //create--stores objects
        LinkedList<Integer> list = new LinkedList<>();

        //add
        list.addLast(1);
        list.addLast(2);
        list.addFirst(0);
        // 0->1->2

        System.out.println(list);

        //remove
        list.removeLast();
        list.removeFirst();
        System.out.println(list);
    
    }
}
