import java.util.*;
public class Valid_Parenthesis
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

    boolean isBalanced(String parent)
    {
        Stack s =new Stack();
        for(int i=0;i<parent.length();i++)
        {
            char ch = parent.charAt(i);
            switch(ch)
            {
                case '(':
                case '{':
                case '[': s.push(ch);
                          break;
                case ')': char ch1 = s.pop();
                          if(ch1 != '(')
                          {
                            return false;
                          }
                          break;
                case '}': char ch2 = s.pop();
                          if(ch2 != '{')
                          {
                            return false;
                          }
                          break;
                case ']': char ch3 = s.pop();
                          if(ch3 != '[')
                          {
                            return false;
                          }
                          break;             
            }
        }
        if(s.isEmpty())
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public static void main(String args[])
    {
        Valid_Parenthesis vp = new Valid_Parenthesis();
        Scanner s1 = new Scanner(System.in);
        String parent;
        System.out.print("Enter the string: ");
        parent = s1.nextLine();

        if(vp.isBalanced(parent))
        {
            System.out.println("Parenthesis is balanced.");
        }
        else
        {
            System.out.println("Parenthesis is not balanced.");
        }
        s1.close();

    }  
}
