import java.util.*;
public class Zig_ZagLinkedList
{
    public static class Node
    {
        int data;
        Node next;
    }

    static Node head;

    void addNode()
    {
        @SuppressWarnings("resource")
        Scanner s1 = new Scanner(System.in);
        System.out.println("Enter the data:");
        int data = s1.nextInt();

        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;

        if(head ==null)
        {
            head =newNode;
        }
        else
        {
            newNode.next = head;
            head = newNode;
        }
        System.out.println(data+" is added successfully.\n");
    }

    Node findMid(Node head)
    {
        Node slow = head , fast = head.next;

        while(fast!=null && fast.next!=null)
        {
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }

    Node Zig_Zag(Node head)
    {
        if(head == null || head.next ==null)
        {
            return head;
        }

        //finding the mid node
        Node mid = findMid(head);

        //reverse the second half
        Node prev = null;
        Node curr = mid.next;
        mid.next = null;
        Node next ;
        while(curr!=null)
        {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        //alternate merging
        Node leftHead = head;
        Node rightHead = prev;

        Node nextLeft, nextRight;

        while(leftHead!=null && rightHead!=null)
        {
            nextLeft = leftHead.next;
            leftHead.next = rightHead;

            nextRight = rightHead.next;
            rightHead.next = nextLeft;

            rightHead = nextRight;
            leftHead = nextLeft;
        }
        return head;

    }

    void printList()
    {
        Node temp = head;
        while(temp!=null)
        {
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("null\n");
    }

    public static void main(String args[])
    {
        Zig_ZagLinkedList zz = new Zig_ZagLinkedList();
        Scanner sc = new Scanner(System.in);
        int choice;
        while(true)
        {
            System.out.println("1. Add node in First.\n2. Print the list.\n3. Convert the Linked List into Zig-Zag Pattern.\n4. Exit the program.\n\nEnter your choice: ");
            choice = sc.nextInt();

            switch(choice)
            {
                case 1: zz.addNode();
                        break;
                
                case 2: zz.printList();
                        break;
                case 3: head = zz.Zig_Zag(head);
                        zz.printList();
                        break;
                case 4: sc.close();
                        System.exit(0);
            }
        }
    }
}
