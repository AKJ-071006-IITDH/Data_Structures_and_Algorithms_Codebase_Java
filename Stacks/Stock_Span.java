//Microsoft Flipkart Adobe Samsung Amazon

//Span is the max no. of consecutive days for which price <= today's price
import java.util.*;
public class Stock_Span
{
    void input(double stocks[],int days)
    {
        Scanner s2 = new Scanner(System.in);
        for(int i=1;i<=days;i++)
        {
            System.out.print("Enter the stock price on Day "+i+" : ");
            stocks[i-1]=s2.nextDouble();
        }
        s2.close();
    }

    public static class Node
    {
        int prevHighIndex;
        Node next;

        Node(int index)
        {
            this.prevHighIndex = index;
            this.next = null;
        }
    }

    public static class Stack
    {
        static Node head=null;

        boolean isEmpty()
        {
            return (head==null);
        }

        void push(int index)
        {
            Node newNode = new Node(index);
            newNode.next = head;
            head = newNode;
        }

        int pop()
        {
            if(isEmpty())
            {
                return -1;
            }
            int index = head.prevHighIndex;
            head = head.next;
            return index;
        }

        int peek()
        {
            if(isEmpty())
            {
                return -1;
            }
            int index = head.prevHighIndex;
            return index;
        }
    }

    void Span(double Stocks[], int span[], int days)
    {
        //span = i- prevHigh Time complexity O(n^2)

        // Using Stacks : Time complexity O(n) Space Complexity O(n)
        Stack s = new Stack();
        span[0]=1;
        s.push(0);
        for(int i=1;i<days;i++)
        {
            int index = s.peek();
            while(Stocks[index]<=Stocks[i])
            {
                s.pop();
                index = s.peek();
                if(s.isEmpty())
                {
                    break;
                }
            }
            span[i] = i-index;
            s.push(i);
            
        }
    }

    public static void main(String args[])
    {
        Stock_Span ss = new Stock_Span();
        int days;
        Scanner s1 = new Scanner(System.in);

        System.out.print("Enter the number of days to have data for a stock: ");
        days = s1.nextInt();

        double stocks[] = new double[days];
        int span[] = new int[days];

        ss.input(stocks,days);

        ss.Span(stocks,span,days);

        for(int i=0;i<days;i++)
        {
            System.out.println("Day "+(i+1)+" : "+span[i]);
        }
        s1.close();
    }
}
