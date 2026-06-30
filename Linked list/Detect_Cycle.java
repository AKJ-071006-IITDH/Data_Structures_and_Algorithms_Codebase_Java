import java.util.*;
public class Detect_Cycle
{
    public static class Node
    {
        int data;
        Node next;
    }
    static Node head,tail;

    void printList()
    {
        Node temp = head;
        while(temp!=null)
        {
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    void addNode()
    {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the data: ");
        int data = sc.nextInt();

        Node newNode = new Node();
        newNode.data = data;
        newNode.next =null;

        if(head==null)
        {
            head = newNode;
            tail=head;
        }
        else
        {
            tail.next = newNode;
            tail = tail.next;
        }
        printList();
    }

    void addCycle(int pos)
    {
        Node temp = head;
        for(int i=1;i<=pos;i++)
        {
            temp= temp.next;
        }
        tail.next = temp;
        System.out.println("Cycle added successfully.");
    }

    void DetectCycle()
    {
        int pos =-1;
        Node slow = head , fast = head;

        while(fast!=null && fast.next !=null)
        {
            slow = slow.next;
            fast = fast.next.next;
            pos++;
            if(slow == fast)
            {
                System.out.println("Cycle is detected at position "+pos);
                return;
            }
        }
        System.out.println("No cycle detected.");
    }

    public static void main(String args[])
    {
        Detect_Cycle dc = new Detect_Cycle();
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        int choice =0;
        
        while(true)
        {
            System.out.print("1. Add a node.\n2. Create a cycle.\n3. Detect a cycle.\n4. Exit.\nEnter your choice: ");
            choice = sc.nextInt();

            switch(choice)
            {
                case 1: dc.addNode();
                        break;
                case 2: System.out.println("Enter the pos to add the cycle:");
                        dc.addCycle(sc.nextInt());
                        break;
                case 3: dc.DetectCycle();
                        break;
                case 4: System.exit(0);
            }
        }


    }
}
