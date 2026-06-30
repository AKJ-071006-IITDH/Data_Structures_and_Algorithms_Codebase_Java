import java.util.*;
public class Binary_Search_Tree
{
    public class TreeNode
    {
        int data;
        TreeNode left;
        TreeNode right;

        TreeNode(int data)
        {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }


    TreeNode insert_Node(TreeNode root,int data)
    {
        TreeNode newNode = new TreeNode(data);
        if(root == null)
        {
            root = newNode;
            System.out.println(data+" is inserted successfully.\n");
            return root; 
        }
        else if(data<root.data)
        {
            root.left=insert_Node(root.left,data);
        }
        else if(data>root.data)
        {
            root.right=insert_Node(root.right, data);
        }
        else
        {
            System.out.println("Duplicate elements not allowed.\n");
        }
        return root;
    }

    TreeNode searchNode(TreeNode root,int data) // O(h) , where h = height of the Tree
    {                                           // O(logn) , avg case
        if(root == null)
        {
            return root;
        }
        else if(data<root.data)
        {
            return searchNode(root.left,data);
        }
        else if(data>root.data)
        {
            return searchNode(root.right,data);
        }
        else
        {
            return root;
        }
    }

    int findMin(TreeNode root)
    {
        if(root.left == null)
        {
            return root.data;
        }
        return findMin(root.left);
    }

    int findMax(TreeNode root)
    {
        if(root.right == null)
        {
            return root.data;
        }
        return findMax(root.right);
    }

    int findPredecessor(TreeNode root)
    {
        if(root.left == null)
        {
            return -9999;
        }
        return findMax(root.left);
    }

    int findSuccessor(TreeNode root)
    {
        if(root.right == null)
        {
            return -9999;
        }
        return findMin(root.right);
    }


    TreeNode delete_Node(TreeNode root , int data)
    {
        TreeNode parent = null;
        TreeNode current = root;

        while(current != null && current.data != data)
        {
            if(data < current.data)
            {
                parent = current;
                current = current.left;
            }
            else
            {
                parent = current;
                current = current.right;
            }
        }

        if(current == null)
        {
            System.out.println("Node not found. Deletion not pereformed.\n");
            return root;
        }
        else
        {
            if(current.left == null && current.right == null)
            {
                if(parent == null)
                {
                    root = null;
                }
                else
                {
                    if(parent.left == current)
                    {
                        parent.left = null;
                    }
                    else
                    {
                        parent.right = null;
                    }
                }
            }
            else if(current.left == null ^ current.right == null)
            {
                TreeNode newChild = (current.left != null)?(current.left):(current.right);

                if(parent == null)
                {
                    root = newChild;
                }
                else
                {
                    if(parent.left == current)
                    {
                        parent.left = newChild;
                    }
                    else
                    {
                        parent.right = newChild;
                    }
                }
            }
            else
            {
                int successor = findSuccessor(current);
                current.data = successor;
                current.right=delete_Node(current.right, successor);
            }
        }
        return root;
    }

    void display_Tree(TreeNode root)
    {
        if(root!=null)
        {
            display_Tree(root.left);
            System.out.print(root.data+"  ");
            display_Tree(root.right);
        }
    }

    void printInRange(TreeNode root , int low,int high)
    {
        if(root == null)
        {
            return;
        }
        if(high < root.data)
        {
            printInRange(root.left, low, high);
        }
        else if(low>root.data)
        {
            printInRange(root.right,low,high);
        }
        else if(root.data >= low && root.data <= high)
        {
            printInRange(root.left, low, high);
            System.out.print(root.data+" ");
            printInRange(root.right,low,high);
        }
    }

    boolean rootToLeafPath(TreeNode root, int leaf)
    {
        if(root == null)
        {
            return false;
        }
        if(root.data == leaf)
        {
            System.out.println(root.data);
            return true ;
        }

        System.out.print(root.data+" ");
        if(leaf<root.data)
        {
            return rootToLeafPath(root.left, leaf);
        }
        else
        {
            return rootToLeafPath(root.right, leaf);
        }
    }

    void mirror_bst(TreeNode root)
    {
        if(root == null)
        {
            return;
        }
        mirror_bst(root.left);
        mirror_bst(root.right);
        
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
    }
    


    public static void main(String args[])
    {
        Binary_Search_Tree bst = new Binary_Search_Tree();
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);

        TreeNode root = null;

        int choice;

        while(true)
        {
            System.out.print("1) Insert a Node.\n2) Search a Node.\n3) Delete a Node.\n4) Display The Tree.\n5) Print nodes in a Range.\n6) Print the path from the root to a leaf.\n7) Exit.\n\nEnter your Choice: ");
            choice = sc.nextInt();
            switch(choice)
            {
                case 1: System.out.print("Enter The data :");
                        int data = sc.nextInt();
                        root = bst.insert_Node(root, data);
                        break;

                case 2: System.out.print("Enter the data to be searched for: ");
                        int data2 = sc.nextInt();
                        if(bst.searchNode(root, data2) != null)
                        {
                            System.out.println(data2+" is found in the BST.\n");
                        }
                        else
                        {
                            System.out.println(data2+" is not found in the BST.\n");
                        }
                        break;

                case 3: System.out.print("Enter the data to be deleted: ");
                        int data3 = sc.nextInt();
                        if(bst.searchNode(root, data3) == null)
                        {
                            System.out.println(data3+" is not found in the BST.\n");
                        }
                        else
                        {
                            System.out.println(data3+" is deleted Successfully.\n");
                            root = bst.delete_Node(root, data3);
                        }
                        break;

                case 4: System.out.println("Inorder Traversal:");
                        bst.display_Tree(root);
                        System.out.println();
                        break;

                case 5: int low , high;
                        System.out.print("Enter the lower range: ");
                        low = sc.nextInt();
                        System.out.print("Enter the higher range: ");
                        high = sc.nextInt();
                        bst.printInRange(root, low, high);
                        System.out.println();
                        break;

                case 6: int leaf;
                        System.out.print("Enter the leaf node: ");
                        leaf = sc.nextInt();
                        if(!bst.rootToLeafPath(root, leaf))
                        {
                            System.out.println("Leaf not found.\n");
                        }
                        else
                        {
                            System.out.println();
                        }
                        break;

                case 7: System.exit(0);

        }
    }
    }
}