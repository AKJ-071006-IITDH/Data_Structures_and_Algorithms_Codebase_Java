import java.util.*;
public class MergeSort_LinkedList
{
    public static class Node
    {
        int data;
        Node next;
    }
    static Node head ;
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

    Node findMid(Node node)
    {
        Node slow = node , fast = node.next;
        while(fast!=null && fast.next !=null)
        {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;//last node of the first half
    }

    Node merge(Node leftHead , Node rightHead)
    {
        Node merged = new Node();
        Node temp = merged;

        while(leftHead!=null && rightHead !=null)
        {
            if(leftHead.data<rightHead.data)
            {
                temp.next = leftHead;
                temp= temp.next;
                leftHead = leftHead.next;
            }
            else
            {
                temp.next = rightHead;
                temp= temp.next;
                rightHead = rightHead.next;
            }
        }

        while(leftHead!=null)
        {
            temp.next = leftHead;
            temp = temp.next;
            leftHead = leftHead.next;
        }

        while(rightHead!=null)
        {
            temp.next = rightHead;
            temp = temp.next;
            rightHead = rightHead.next;
        }

        return merged.next;
    }

    Node MergeSort(Node head)
    {
       if(head ==null || head.next ==null)
       {
          return head;
       }
       Node mid = findMid(head);

       Node leftHalf = head;
       Node rightHalf = mid.next;
       mid.next = null;
       Node leftHead=MergeSort(leftHalf);
       Node rightHead =MergeSort(rightHalf);
       
       return merge(leftHead,rightHead);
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
        MergeSort_LinkedList ml = new MergeSort_LinkedList();
        Scanner sc = new Scanner(System.in);
        int choice;
        while(true)
        {
            System.out.println("1. Add node in First.\n2. Print the list.\n3. Sort the Linked List(Merge Sort).\n4. Exit the program.\n\nEnter your choice: ");
            choice = sc.nextInt();

            switch(choice)
            {
                case 1: ml.addNode();
                        break;
                
                case 2: ml.printList();
                        break;
                case 3: head = ml.MergeSort(head);
                        System.out.println("The linked list has been sorted.\n");
                        break;
                case 4: sc.close();
                        System.exit(0);
            }
        }
    }
}
