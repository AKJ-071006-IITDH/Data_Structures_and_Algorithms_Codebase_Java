//Two ways to do it:
//1: to make Enqueue o/p in O(n) and Dequeue in O(1)
//2: to make Enqueue o/p in O(1) and Dequeue in O(n)

public class Queue_Two_Stacks
{
    public class Node
    {
        int data;
        Node next;
        Node(int data)
        {
            this.data = data;
        }
    }
    public class Stack
    {
        Node top = null;
        boolean isEmpty()
        {
            return (top==null);
        }

        void push(int data)
        {
            Node newNode = new Node(data);
            newNode.next = top;
            top = newNode;
        }

        int pop()
        {
            if(isEmpty())
            {
                return -9999;
            }
            int val = top.data;
            top = top.next;
            return val; 
        }

        int peek()
        {
            if(isEmpty())
            {
                return -9999;
            }
            return top.data;
        }
    }

    public class Queue1 //Type 1
    {
        Stack s1 = new Stack();
        Stack s2 = new Stack();
        
        void Enqueue(int data)
        {
            if(s1.isEmpty())
            {
                s1.push(data);
                return;
            }
            while(!s1.isEmpty())
            {
                s2.push(s1.pop());
            }
            s1.push(data);
            while(!s2.isEmpty())
            {
                s1.push(s2.pop());
            }
        }

        int dequeue()
        {
            return s1.pop();
        }
    }

    public class Queue2 //Type 2
    {
        Stack s3 = new Stack();
        Stack s4 = new Stack();

        void Enqueue(int data)
        {
            s3.push(data);
        }

        int dequeue()
        {
            while(!s3.isEmpty())
            {
                s4.push(s3.pop());
            }
            int val = s4.pop();
            while(!s4.isEmpty())
            {
                s3.push(s4.pop());
            }
            return val;
        }

    }

    public static void main(String args[])
    {
        System.out.println("Implementing Queue using Two Stacks:");
        Queue_Two_Stacks qts = new Queue_Two_Stacks();
        Queue1 q1 = qts.new Queue1();
        //- Queue1 is likely an inner class, meaning it needs to be created 
        //within an instance of its outer class (Queue_Two_Stacks).
        //When you try to instantiate Queue1 like this: Queue1 q1 = new Queue1();
        // Java doesn’t know which instance of Queue_Two_Stacks it belongs to.

        q1.Enqueue(1);
        q1.Enqueue(2);
        q1.Enqueue(3);
        q1.Enqueue(4);
        q1.Enqueue(5);

        System.out.println(q1.dequeue());
        System.out.println(q1.dequeue());
        System.out.println(q1.dequeue());
        System.out.println(q1.dequeue());
        System.out.println(q1.dequeue());

        Queue2 q2 = qts.new Queue2();

        q2.Enqueue(1);
        q2.Enqueue(2);
        q2.Enqueue(3);
        q2.Enqueue(4);
        q2.Enqueue(5);

        System.out.println(q2.dequeue());
        System.out.println(q2.dequeue());
        System.out.println(q2.dequeue());
        System.out.println(q2.dequeue());
        System.out.println(q2.dequeue());

    }
}
