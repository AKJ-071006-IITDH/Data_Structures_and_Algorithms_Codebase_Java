import java.util.*;
public class Stack_LinkedList
{

    public static class Node
    {
        int data;
        Node next;

        Node(int data)
        {
            this.data = data;
            this.next =null;
        }
    }

    public static class Stack
    {
        static Node head = null;

        public Boolean isEmpty()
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
            int data = head.data;
            head = head.next;
            return data;
        }

        public int peek()
        {
            return head.data;
        }
    }

    public static void main(String args[])
    {
        Stack s = new Stack();
        Scanner sc = new Scanner(System.in);
        while(true)
        {
            System.out.print("1. Push A data.\n2. Pop.\n3. Peek.\n4.Exit.\n\nEnter your choice: ");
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
                case 4: sc.close();
                        System.exit(0);
            }
        }

        
    }
}
