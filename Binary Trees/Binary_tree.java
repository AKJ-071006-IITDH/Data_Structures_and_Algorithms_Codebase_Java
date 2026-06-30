import java.util.*;
public class Binary_tree
{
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

    public class QueueNode
    {
        TreeNode node;
        QueueNode next;

        QueueNode(TreeNode node)
        {
            this.node = node;
            this.next = null;
        }
    }

    public class Queue
    {
        QueueNode front =null, rear =null;
        boolean isEmpty()
        {
            return (front==null);
        }

        void Enqueue(TreeNode node)
        {
            QueueNode temp = new QueueNode(node);
            if(isEmpty())
            {
               front = rear = temp;
               return;
            }
            rear.next = temp;
            rear = rear.next;
        }

        TreeNode Dequeue()
        {
            if(isEmpty())
            {
                return null;
            }
            TreeNode temp = front.node;
            front = front.next;
            return temp;
        }
    }

    public TreeNode root =null;

    void Pre_Order(TreeNode root)
    {
        if(root!=null)
        {
            System.out.print(root.data+"\t");
            Pre_Order(root.leftChild);
            Pre_Order(root.rightChild);
        }
    }

    void In_Order(TreeNode root)
    {
        if(root!=null)
        {
            In_Order(root.leftChild);
            System.out.print(root.data+"\t");
            In_Order(root.rightChild);
        }
    }

    void Post_Order(TreeNode root)
    {
        if(root!=null)
        {
            Post_Order(root.leftChild);
            Post_Order(root.rightChild);
            System.out.print(root.data+"\t");
        }
    }

    void Level_Order(TreeNode root)
    {
        Queue q3 = new Queue();
        TreeNode temp;
        if(root==null)
        {
            return;
        }
        q3.Enqueue(root);
        while(!q3.isEmpty())
        {
            temp = q3.Dequeue();
            System.out.print(temp.data+"\t");
            if(temp.leftChild != null)
            {
                q3.Enqueue(temp.leftChild);
            }
            if(temp.rightChild !=null)
            {
                q3.Enqueue(temp.rightChild);
            }
        }
    }

    void insert(int data)
    {
        TreeNode newNode = new TreeNode(data);
        TreeNode current = root;
        TreeNode temp ;
        Queue q = new Queue();
        if(root==null)
        {
            root = newNode;
            return;
        }
        q.Enqueue(current);
        while(!q.isEmpty())
        {
            temp = q.Dequeue();
            if(temp.leftChild == null)
            {
                temp.leftChild = newNode;
                return;
            }
            else
            {
                q.Enqueue(temp.leftChild);
            }

            if(temp.rightChild == null)
            {
                temp.rightChild = newNode;
                return ;
            }
            else
            {
                q.Enqueue(temp.rightChild);
            }
        }

    }

    boolean search(TreeNode root,int data)
    {
        Queue q2 = new Queue();
        TreeNode temp ;
        if(root == null)
        {
            return false;
        }
        q2.Enqueue(root);
        while(!q2.isEmpty())
        {
            temp = q2.Dequeue();
            if(temp.data == data)
            {
                return true;
            }
            if(temp.leftChild !=null)
            {
                q2.Enqueue(temp.leftChild);
            }
            if(temp.rightChild != null)
            {
                q2.Enqueue(temp.rightChild);
            }
        }
        return false;
    }

    void delete(int data)
    {
        
    }

    int findHeight(TreeNode root)
    {
        int leftHeight, rightHeight;

        if(root == null)
        {
            return -1;
        }
        
        leftHeight = findHeight(root.leftChild);
        rightHeight = findHeight(root.rightChild);

        return (leftHeight>rightHeight)?(leftHeight+1):(rightHeight+1);
    }

    int count_num_nodes(TreeNode root)
    {
        if(root == null)
        {
            return 0;
        }
        return (1+count_num_nodes(root.leftChild)+count_num_nodes(root.rightChild));
    }

    int sum_nodes(TreeNode root)
    {
        if(root == null)
        {
            return 0;
        }
        return (root.data + sum_nodes(root.leftChild)+ sum_nodes(root.rightChild));
    }

    public static void main(String args[])
    {
        Binary_tree bt = new Binary_tree();
        Scanner sc = new Scanner(System.in);

        int choice;
        while(true)
        {
            System.out.print("1) Add a node.\n2) Search a Node.\n3) Delete a node.\n4) Tree Traversal.\n5) Find the Heigth of the Tree.\n6)Count the number of nodes in the Tree.\n7)Sum of the Nodes in the Tree.\n8)Exit.\n\nEnter your choice: ");
            choice = sc.nextInt();
            
            switch(choice)
            {
                case 1: int data;
                        System.out.print("Enter the data: ");
                        data = sc.nextInt();
                        bt.insert(data);
                        System.out.println(data+" has been inserted Successfully.\n");
                        break;
                
                case 2: int dt;
                        System.out.print("Enter the data to be searched: ");
                        dt = sc.nextInt();
                        if(bt.search(bt.root,dt))
                        {
                            System.out.println(dt+" is found in the Tree.\n");
                        }
                        else
                        {
                            System.out.println(dt+" is not found in the Tree.\n");
                        }
                        break;

                case 3: int dt2;
                        System.out.print("Enter the data to be Deleted: ");
                        dt2 = sc.nextInt();
                        if(!bt.search(bt.root, dt2))
                        {
                            System.out.println(dt2+" is not found in the Tree.\n");
                        }
                        else
                        {
                            bt.delete(dt2);
                            System.out.println(dt2+" is deleted succesfully.\n");
                        }
                        break;

                case 4: int choice2;
                        System.out.println("\n1)Pre-Order Traversal\n2)In-Order Traversal\n3)Post-Order Traversal\n4)Level-Order Traversal\nEnter your choice: ");
                        choice2 = sc.nextInt();
                        switch(choice2)
                        {
                            case 1: bt.Pre_Order(bt.root);
                                    System.out.println();
                                    break;
                            case 2: bt.In_Order(bt.root);
                                    System.out.println();
                                    break;
                            case 3: bt.Post_Order(bt.root);
                                    System.out.println();
                                    break;
                            case 4: bt.Level_Order(bt.root);
                                    System.out.println();
                                    break;
                        }
                        break;
                
                case 5: System.out.println("The Height of the Tree is "+bt.findHeight(bt.root)+"\n");
                        break;
                
                case 6: System.out.println("Number of nodes in the Tree is "+bt.count_num_nodes(bt.root));
                        break;

                case 7: System.out.println("Sum of nodes in the Tree is "+bt.sum_nodes(bt.root));
                        break;

                case 8: System.exit(0);
                sc.close();
            }
        }
    }
}