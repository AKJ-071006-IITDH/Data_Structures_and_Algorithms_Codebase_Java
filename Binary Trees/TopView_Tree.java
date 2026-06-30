import java.util.*;
//HashMap in JAVA
public class TopView_Tree
{
    //1) HashMap<String,Integer> map = new HashMap<>();
         //map.put(key,value);
         //map.get(key);

    //2) Horizontal Distance

    public class TreeNode
    {
        int data;
        TreeNode leftChild;
        TreeNode rightChild;

        TreeNode(int data)
        {
            this.data = data;
            this.leftChild = null;
            this.rightChild = null;
        }
    }

    public class Info
    {
        TreeNode node;
        int hd;
        Info(TreeNode node ,int hd)
        {
            this.node = node;
            this.hd = hd;
        }
    }

    public class QueueNode
    {
        Info node;
        QueueNode next;

        QueueNode(TreeNode node,int hd)
        {
            this.node = new Info(node,hd);
            this.next = null;
        }
    }

    public class Queue
    {
        QueueNode front = null , rear = null;

        boolean isEmpty()
        {
            return (front==null);
        }

        void Enqueue(Info node)
        {
            QueueNode temp = new QueueNode(node.node, node.hd);
            if(isEmpty())
            {
                front = rear = temp;;
                return;
            }
            rear.next = temp;
            rear = rear.next;
        }

        Info Dequeue()
        {
           if(isEmpty())
           {
              return null;
           }

           Info temp = front.node;
           front = front.next;
           return temp;
        }
    }



    void Top_View(TreeNode root)
    {
        HashMap<Integer,TreeNode> map = new HashMap<>();
        Queue q1 = new Queue();
        Info currInfo;
        int maxHD=0, minHD=0;
        if(root == null)
        {
            return;
        }
        q1.Enqueue(new Info(root,0));

        while(!q1.isEmpty())
        {
            currInfo = q1.Dequeue();
            if(!map.containsKey(currInfo.hd))
            {
                map.put(currInfo.hd, currInfo.node);
            }

            if(currInfo.node.leftChild != null)
            {
                int curr_hd = currInfo.hd-1;
                minHD = Math.min(curr_hd,minHD);
                q1.Enqueue(new Info(currInfo.node.leftChild,curr_hd));
            }

            if(currInfo.node.rightChild != null)
            {
                int curr_hd = currInfo.hd +1;
                maxHD = Math.max(curr_hd , maxHD);
                q1.Enqueue(new Info(currInfo.node.rightChild,curr_hd));
            }
        }

        System.out.print("Top view of the Binary Tree : ");

        for(int i= minHD ; i<= maxHD ;i++)
        {
            System.out.print((map.get(i)).data+"    ");
        }

    }

    public static void main(String args[])
    {
        
    }
}
