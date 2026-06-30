import java.util.*;
public class Stack_ArrayList
{
    public static class Stack
    {
        static ArrayList<Integer> stack = new ArrayList<>();

        //isEmptyStack
        public boolean isEmpty()
        {
            return (stack.size() == 0);
        }

        //push
        public void push(int data)
        {
            stack.add(data);
        }

        //pop
        public int pop()
        {
            if(isEmpty())
            {
                return -9999;
            }
            int data = stack.get(stack.size()-1);
            stack.remove(stack.size()-1);
            return data;
        }

        //peek or //top
        public int peek()
        {
            if(isEmpty())
            {
                return -9999;
            }
            int data = stack.get(stack.size()-1);
            return data;
        }
    }

    public static void main(String args[])
    {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);

        while(!s.isEmpty())
        {
            System.out.println(s.peek());
            s.pop();
        }
    }
}