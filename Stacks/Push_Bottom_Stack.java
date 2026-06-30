//amazon
import java.util.*;
public class Push_Bottom_Stack
{
    public static class Node
    {
        int data;
        Node next;

        Node(int data)
        {
            this.data = data;
            this.next = null;
        }
    }
    static Node head =null;

    public static class Stack
    {
        public boolean isEmpty()
        {
            return (head==null);
        }

        public void push(int data)
        {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
        }

        public int pop()
        {
            int val = head.data;
            head = head.next;
            return val;
        }

        public int peek()
        {
            return head.data;
        }
    }

    public void pushBottom(int data)
    {
        Node temp = head;
        Node newNode = new Node(data);

        while(temp.next != null)
        {
            temp= temp.next;
        }
        temp.next = newNode;
    }

    public static void main(String args[])
    {
        Push_Bottom_Stack pbs = new Push_Bottom_Stack();
        Stack s = new Stack();
        Scanner sc = new Scanner(System.in);
        while(true)
        {
            System.out.print("1. Push A data.\n2. Pop.\n3. Peek.\n4. Push at Bottom.\n5.Exit.\n\nEnter your choice: ");
            int choice = sc.nextInt();
            switch(choice)
            {
                case 1: System.out.print("Enter the data: ");
                        int data = sc.nextInt();
                        s.push(data);
                        System.out.println("data added successfully.\n");
                        break;
                case 2: if(s.isEmpty())
                        {
                            System.out.println("The Stack is Empty!!.\n");
                            break;
                        }
                        int val = s.pop();
                        System.out.println("The data popped is : "+val);
                        break;
                case 3: if(s.isEmpty())
                        {
                            System.out.println("The Stack is Empty!!.\n");
                            break;
                        }
                        int val1 =s.peek();
                        System.out.println("The data at the Top of Stack is "+val1);
                        break;
                case 4: System.out.print("Enter the data: ");
                        int data1 = sc.nextInt();
                        pbs.pushBottom(data1);
                        System.out.println("data added successfully at bottom.\n");
                        break;
                case 5: sc.close();
                        System.exit(0);
            }
        }

        
    }
}
