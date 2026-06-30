//Microsoft Flipkart paytm Adobe Amazon
import java.util.*;
public class Reverse_String
{
    static StringBuilder str ;
    void input()
    {
        Scanner s1 = new Scanner(System.in);
        System.out.print("Enter the string: ");
        str = new StringBuilder(s1.nextLine());
        s1.close();
    }

    public static class Node
    {
        char data;
        Node next;

        Node(char data)
        {
            this.data = data;
            this.next = null;
        }
    }

    public static class Stack
    {
        static Node head=null;
        public boolean isEmpty()
        {
            return (head==null);
        }

        public void push(char data)
        {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
        }
        public char pop()
        {
            char data = head.data;
            head = head.next;
            return data;
        }
    }
    public static void main(String args[])
    {
        Reverse_String rs = new Reverse_String();
        rs.input();
        Stack s = new Stack();
        for(int i=0;i<str.length();i++)
        {
            s.push(str.charAt(i));
        }
        int i=0;
        while(!s.isEmpty())
        {
            str.setCharAt(i,s.pop());
            i++;
        }

        System.out.println("The reversed String is : "+str);
    }
}
