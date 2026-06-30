import java.util.*;
public class First_NonRepeating
{
    public class Node
    {
        char data;
        Node next;

        Node(char data)
        {
            this.data = data;
        }
    }

    public class Queue
    {
        Node front = null , rear = null;

        boolean isEmpty()
        {
            return (front==null);
        }

        void Enqueue(char data)
        {
            Node newNode = new Node(data);
            if(isEmpty())
            {
                front = rear = newNode;
            }
            else
            {
                rear.next = newNode;
                rear = rear.next;
            }
        }

        char Dequeue()
        {
            if(isEmpty())
            {
                return ' ';
            }
            else
            {
                char val;
                if(front==rear)
                {
                    val = front.data;
                    front = rear =null;
                }
                else
                {
                    val = front.data;
                    front = front.next;
                }
                return val;
            }
        }
    }

    void firstNonRepeating(String str)
    {
        Queue q = new Queue();
        int freq[] = new int[26];
        for(int i=0;i<26;i++)
        {
            freq[i] = 0;
        }
        for(int i=0;i<str.length();i++)
        {
            q.Enqueue(str.charAt(i));
            freq[(int)str.charAt(i)-97]+=1;
            while(!q.isEmpty()&& freq[q.front.data -'a']>1)
            {
                q.Dequeue();
            }
            if(q.isEmpty())
            {
                System.out.print("_ ");
            }
            else
            {
                System.out.print(q.front.data+" ");
            }
        }
        
    }

    public static void main(String args[])
    {
        First_NonRepeating fnr = new First_NonRepeating();
        Scanner s1 = new Scanner(System.in);
        System.out.print("Enter the set of characters: ");
        String chars = s1.nextLine();
        fnr.firstNonRepeating(chars);
        s1.close();
    }
}
