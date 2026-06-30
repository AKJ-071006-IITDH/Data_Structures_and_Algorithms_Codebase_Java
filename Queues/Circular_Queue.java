public class Circular_Queue
{

    public static class CQueue
    {
        int arr[];
        int size;
        int front , rear;

        CQueue(int n)
        {
            arr = new int[n];
            front = rear =-1;
            size = n;
        }

        boolean isEmpty()
        {
            return(rear==-1);
        }

        boolean isFull()
        {
            return ((rear+1)%size == front);
        }

        void Enqueue(int data)
        {
            if(isFull())
            {
                System.out.println("Queue is full.\n");
                return;
            }
            if(isEmpty())
            {
                front=rear =0;
                arr[rear] = data;
            }
            else
            {
                rear = (rear+1)%size;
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
                int data;
                if(front==rear)
                {
                    data = arr[front];
                    front = rear =-1;
                }
                else
                {
                    data = arr[front];
                    front = (front+1)%size;
                }
                System.out.println(data+" is removed");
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
                int data = arr[front];
                return data;
            }
        }
    }
    public static void main(String args[])
    {
        CQueue cq = new CQueue(5);
        cq.Enqueue(1);
        cq.Enqueue(2);
        cq.Enqueue(3);
        cq.Enqueue(4);
        cq.Enqueue(5);
        cq.Enqueue(6);

        cq.Dequeue();
        cq.Dequeue();
        cq.Dequeue();

        cq.Enqueue(6);
        cq.Enqueue(7);

    }
}
