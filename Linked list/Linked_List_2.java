import java.util.*;
public class Linked_List_2
{
    public static class Node
    {
        int data;
        Node next;
    }

    public Node head,tail;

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
        
        int choice=0;
        System.out.println("->Enter 1 to add your Node at last.\n->Enter 2 to add your Node at the front.\nEnter your choice");
        choice = sc.nextInt();
        switch(choice)
        {
            case 1://Adding the node at the end
                   if(head==null)
                   {
                     head = newNode;
                     tail = head;
                   }
                   else
                   {
                     tail.next = newNode;
                     tail = tail.next;
                   }
                   break;
            
            case 2://Adding the node at the front
                  if(head==null)
                  {
                     head = newNode;
                     tail = newNode;
                  }
                  else
                  {
                     newNode.next = head;
                     head = newNode;
                  }
                  break;
        }
    }

    boolean searchNode(int data)
    {
        Node temp = head;
        while(temp!=null)
        {
            if(temp.data == data)
            {
                return true;
            }
            temp= temp.next;
        }
        return false;

    }

    void removeNode(int data)
    {
        if(head.data ==data)
        {
            head = head.next;
            return;
        }
        Node temp = head;
        while(temp!=null)
        {
            if(temp.next!=null)
            {
                if(temp.next.data == data)
                {
                    temp.next = temp.next.next;
                    break;
                }
                temp = temp.next;
            }
        }
    }

    void reverseList(Node head)
    {
        //iterative approach O(n)
        Node prev =null;
        Node curr = head;
        Node next;
        tail = head;
        while(curr!=null)
        {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    void reverseRecursive(Node current)
    {
        if(current==null || current.next ==null)
        {
            head = current;
            return;
        }
        reverseRecursive(current.next);
        current.next.next = current;
        current.next = null;

    }

    public Node findMid(Node head)//Slow-fast approach
    {
        Node slow =head, fast = head;
        while(fast!=null && fast.next !=null)
        {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public boolean checkPallindrome()
    {
        if(head==null || head.next==null)
        {
            return true;
        }

        //find Mid
        Node mid = findMid(head);

        //reverse second half
        Node prev =null;
        Node curr = mid;
        Node next;
        tail = head;
        while(curr!=null)
        {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        //check left and right half
        Node right = prev;
        Node left = head;

        while(right!=null)
        {
            if(left.data != right.data)
            {
                return false;
            }
            left= left.next;
            right = right.next;
        }
        return true;
    }

    public static void main(String args[])
    {
        Linked_List_2 l2 = new Linked_List_2();
        @SuppressWarnings("resource")
        Scanner s1 = new Scanner(System.in);
        while(true)
        {
            System.out.println("1. Add a node.\n2. Delete a node.\n3. Search for a node.\n4. Print the List.\n5. Reverse the List.\n6. Reverse the List(Recursively).\n7. Exit the program.\n");
            int choice = s1.nextInt();
            switch(choice)
            {
                case 1: l2.addNode();
                        break;
                case 2: System.out.print("Enter the data to be deleted: ");
                        int dt = s1.nextInt();
                        if(l2.searchNode(dt))
                        {
                            l2.removeNode(dt);
                            System.out.println(dt+" has been deleted successfully.");
                        }
                        else
                        {
                            System.out.println(dt+" is not present in the List.");
                        }
                        break;
                case 3: System.out.print("Enter the data to be searched: ");
                        int dt2 = s1.nextInt();
                        if(l2.searchNode(dt2))
                        {
                            System.out.println(dt2+" found in the List.");
                        }
                        else
                        {
                            System.out.println(dt2+" is not found in the List.");
                        }
                        break;

                case 4: l2.printList();
                        break;
                case 5: System.out.println("The List is reversed.");
                        l2.reverseList(l2.head);
                        break;
                case 6: System.out.println("The List is reversed.");
                        l2.tail = l2.head;
                        l2.reverseRecursive(l2.head);
                        break;
                case 7: System.out.println("Exiting the program.!!!");
                        System.exit(0);
                default:
                        if(l2.checkPallindrome())
                        {
                            System.out.println("Pallindrome");
                        }
                        else
                        {
                            System.out.println("Not a pallindrome");
                        }

            }
        }
        
        
    }
}
