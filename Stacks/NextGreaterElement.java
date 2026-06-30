import java.util.*;
public class NextGreaterElement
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

    public static class Stack
    {
        static Node head = null;

        boolean isEmpty()
        {
            return (head==null);
        }

        void push(int data)
        {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
        }

        int pop()
        {
            int data = head.data;
            head = head.next;
            return data;
        }

        int peek()
        {
            return head.data;
        }
    }

    void input(int arr[], int size)
    {
        Scanner s2 = new Scanner(System.in);
        System.out.println("Enter the array:");
        for(int i=0;i<size;i++)
        {
            arr[i] = s2.nextInt();
        }
        System.out.print("Array: ");
        for(int i=0;i<size;i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        s2.close();
    }

    void NextGreater(int arr[], int nextGreater[], int size)
    {
        Stack s = new Stack();
        for(int i=size-1;i>=0;i--)
        {
            while(!s.isEmpty() && arr[s.peek()]<=arr[i])
            {
                s.pop();
            }
            if(s.isEmpty())
            {
                nextGreater[i]= -1;
            }
            else
            {
                nextGreater[i] = arr[s.peek()];
            }
            s.push(i);
        }
    }
    public static void main(String args[])
    {
        NextGreaterElement nge = new NextGreaterElement();
        Scanner s1 = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = s1.nextInt();
        int arr[] = new int[size];
        int nextGreater[] = new int[size];
        nge.input(arr,size);

        nge.NextGreater(arr, nextGreater, size);
        System.out.print("Next Greater Right: ");
        for(int i=0;i<size;i++)
        {
            System.out.print(nextGreater[i]+" ");
        }
        s1.close();

    }
}
