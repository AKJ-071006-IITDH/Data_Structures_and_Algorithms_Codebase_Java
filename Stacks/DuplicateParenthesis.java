import java.util.*;
public class DuplicateParenthesis
{
    public static class Node
    {
        char data;
        Node next;

        Node(char brac)
        {
            this.data = brac;
            this.next = null;
        }
    }

    public static class Stack
    {
        static Node top = null;

        boolean isEmpty()
        {
            return (top==null);
        }

        void push(char data)
        {
            Node newNode = new Node(data);
            newNode.next = top;
            top = newNode;
        }

        char pop()
        {
            char val = top.data;
            top = top.next;
            return val;
        }

        char peek()
        {
            return top.data;
        }
    }

    boolean isDuplicate(String exp)
    {
        Stack s = new Stack();

        for(int i=0;i<exp.length();i++)
        {
            char ch = exp.charAt(i);
            switch(ch)
            {
                case ')': char c1 = s.peek();
                          if(c1=='(')
                          {
                            return true;
                          }
                          while(s.peek()!='(')
                          {
                            s.pop();
                          }
                          s.pop();
                          break;
                default : s.push(ch);
            }
        }
        return false;
    }

    public static void main(String args[])
    {
        DuplicateParenthesis dp = new DuplicateParenthesis();
        Scanner s1 = new Scanner(System.in);
        String exp;
        System.out.print("Enter the string: ");
        exp = s1.nextLine();

        if(dp.isDuplicate(exp))
        {
            System.out.println("Duplicate Parenthesis.");
        }
        else
        {
            System.out.println("No Duplicate Parenthesis.");
        }
        s1.close();

    }  
}
