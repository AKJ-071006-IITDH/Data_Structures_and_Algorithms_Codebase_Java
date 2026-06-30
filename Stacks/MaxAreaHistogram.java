import java.util.*;
public class MaxAreaHistogram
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
        Node top = null;// making it static will cause the left and right smallest function to use the same stack , causing interference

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
            int val = top.data;
            top = top.next;
            return val;
        }

        int peek()
        {
            return top.data;
        }
    }

    void leftSmallest(int heights[], int leftSmallest[])
    {
        Stack s = new Stack();
        for(int i=0;i<heights.length;i++)
        {
            while(!s.isEmpty() && heights[s.peek()]>=heights[i])
            {
                s.pop();
            }
            if(s.isEmpty())
            {
                leftSmallest[i]= -1;
            }
            else
            {
                leftSmallest[i] = s.peek();
            }
            s.push(i);
        }
    }

    void rightSmallest(int heights[], int rightSmallest[])
    {
        Stack s = new Stack();
        for(int i=heights.length-1;i>=0;i--)
        {
            while(!s.isEmpty() && heights[s.peek()]>=heights[i])
            {
                s.pop();
            }
            if(s.isEmpty())
            {
                rightSmallest[i]= heights.length;
            }
            else
            {
                rightSmallest[i] = s.peek();
            }
            s.push(i);
        }
    }



    int MaxArea(int heights[], int leftSmallest[],int rightSmallest[])
    {
        int max =0;
        for(int i=0;i<heights.length ;i++)
        {
            int height = heights[i];
            int width = rightSmallest[i] - leftSmallest[i]-1;
            int curr_area = height*width;
            if(curr_area > max)
            {
                max = curr_area;
            }
        }
        return max;
    }

    public static void main(String args[])
    {
        MaxAreaHistogram mah = new MaxAreaHistogram();
        Scanner s1 = new Scanner(System.in);
        int size;
        System.out.print("Enter the size of the array: ");
        size = s1.nextInt();
        int heights[] = new int[size];
        int leftSmallest[] = new int[size];
        int rightSmallest[] = new int[size];

        System.out.println("Enter the height array:");
        for(int i=0;i<size;i++)
        {
            heights[i]= s1.nextInt();
        }
        mah.leftSmallest(heights,leftSmallest);
        mah.rightSmallest(heights,rightSmallest);
        System.out.println("The max area in the Histogram is : "+mah.MaxArea(heights,leftSmallest,rightSmallest));
        s1.close();
    }

}
