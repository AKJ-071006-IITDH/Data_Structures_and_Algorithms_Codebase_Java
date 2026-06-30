import java.util.*;
public class Queue_JCF
{
    public static void main(String args[])
    {
        Queue<Integer> q = new LinkedList<>(); //ArrayDeque
        //because queue is an interface and it is used by two classes
        //Linked List and ArrayDeque

        q.add(10);
        q.add(20);
        q.add(30);

        while(!q.isEmpty())
        {
            System.out.println(q.peek());
            q.remove();
        }
    }
}
