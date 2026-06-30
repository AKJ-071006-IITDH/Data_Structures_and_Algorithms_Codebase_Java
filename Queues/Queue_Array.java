public class Queue_Array
{
    public static class Queue
    {
        int arr[];
        int size;
        int front,rear;

        Queue(int n)
        {
            arr = new int[n];
            size = n;
            front =-1;
            rear =-1;
        }

        public boolean isEmpty()
        {
            return(rear==-1);
        }

        void Enqueue(int data)
        {
            if(rear == size-1)
            {
                System.out.println("Queue is full.\n");
                return;
            }
            if(isEmpty())
            {
                front=rear=0;
                arr[rear] = data;
            }
            else
            {
                rear+=1;
                arr[rear] = data;
            }
            System.out.println(data+" is added.\n");
        }

        int Dequeue()
        {
            if(isEmpty())
            {
                System.out.println("Queue is Empty.\n");
                return -9999;
            }
            else
            {
                int data = arr[front++];
                if(front>rear)
                {
                    front = rear = -1;
                }
                System.out.println(data+" is removed.\n");
                return data;
            }
        }

        int peek()
        {
            if(isEmpty())
            {
                System.out.println("Queue is Empty.\n");
                return -9999;
            }
            else
            {
                return arr[front];
            }
        }
    }
    public static void main(String args[])
    {
        Queue q = new Queue(5);
        q.Enqueue(1);
        q.Enqueue(2);
        q.Enqueue(3);
        q.Enqueue(4);
        q.Enqueue(5);
        q.Enqueue(6);

        q.Dequeue();
        q.Dequeue();
        q.Dequeue();
        q.Dequeue();
        q.Dequeue();
        q.Dequeue();
    }
}