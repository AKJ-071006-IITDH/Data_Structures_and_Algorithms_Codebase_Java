import java.util.*;
public class TrappingRainWater
{
    public class Node
    {
        int data;
        Node next;

        Node(int data)
        {
            this.data = data;
            this.next = null;
        }
    }

    public class Stack
    {
        Node top = null;

        boolean isEmpty()
        {
            return(top==null);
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
                return -1;
            }
            int val = top.data;
            top = top.next;
            return val;
        }

        int peek()
        {
            if(isEmpty())
            {
                return -1;
            }
            return (top.data);
        }
    }

    int maxWater(int arr[])
    {
        int total_water =0;
        Stack s = new Stack();
        for(int i=0;i<arr.length;i++)
        {
            while(!s.isEmpty() && arr[i]>arr[s.peek()])
            {
                int bottom = s.pop();
                if(s.isEmpty())
                {
                    break;
                }
                int left = s.peek();
                int width = i-left-1;
                int heightDiff = Math.min(arr[left],arr[i])-arr[bottom];

                total_water+= width*heightDiff;
            }
            s.push(i);
        }
        return total_water;
    }

    public static void main(String[] args)
    {
        TrappingRainWater trw = new TrappingRainWater();
        Scanner sc = new Scanner(System.in);
        int arr[];
        int size;
        System.out.print("Enter the size of the height array: ");
        size = sc.nextInt();
        arr = new int[size];
        System.out.println("Enter the Height array:");
        for(int i=0;i<size;i++)
        {
            arr[i]= sc.nextInt();
        }
        sc.close();
        int water = trw.maxWater(arr);
        System.out.println("The total water trapped is: "+water);
    }
}