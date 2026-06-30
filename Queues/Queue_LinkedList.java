public class Queue_LinkedList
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

    public static class Queue
    {
        Node front=null , rear =null;

        public boolean isEmpty()
        {
            return (front==null);
        }

        public void Enqueue(int data)
        {
            Node newNode = new Node(data);
            if(isEmpty())
            {
                front = rear = newNode;
            }
            else
            {
                rear.next = newNode;
                rear = newNode;
            }
        }

        public int Dequeue()
        {
            if(isEmpty())
            {
                System.out.println("Queue is Empty.\n");
                return -9999;
            }
            else
            {
                int data = front.data;
                front = front.next;
                return data;
            }
        }

        public int peek()
        {
            if(isEmpty())
            {
                System.out.println("Queue is Empty.\n");
                return -9999;
            }
            else
            {
                return front.data;
            }
        }
    }

    public static void main(String args[])
    {

    }
}
