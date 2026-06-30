import java.util.*;
public class SortedArray_To_BalancedBST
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

    TreeNode build_BST(int arr[],int low, int high)
    {
        if(low>high)
        {
            return null;
        }
        int mid = low+(high-low)/2;

        TreeNode root = new TreeNode(arr[mid]);

        root.left = build_BST(arr,low,mid-1);
        root.right = build_BST(arr,mid+1,high);
        
        return root;
    }

    void PreOrder(TreeNode root)
    {
        Stack<TreeNode> s1 = new Stack<>();
        while(true)
        {
            while(root!=null)
            {
                System.out.print(root.data+"  ");
                s1.push(root);
                root = root.left;
            }
            if(s1.isEmpty())
            {
                break;
            }
            root = s1.pop();
            root = root.right;
        }
        System.out.println();
    }

    void InOrder(TreeNode root)
    {
        Stack<TreeNode> s2 = new Stack<>();
        TreeNode curr = root;

        while(curr != null || !s2.isEmpty())
        {
            while(curr!=null)
            {
                s2.push(curr);
                curr = curr.left;
            }
            curr = s2.pop();
            if(curr == null)
            {
                break;
            }
            System.out.print(curr.data+"  ");

            curr = curr.right;
        }
        System.out.println();
    }

    void PostOrder(TreeNode root)
    {
        Stack<TreeNode> s3 = new Stack<>();
        TreeNode prev = null;
        do{
            while(root!=null)
            {
                s3.push(root);
                root = root.left;
            }
            while(root == null && !s3.isEmpty())
            {
                root = s3.peek();
                if(root.right == null || root.right == prev)
                {
                    System.out.print(root.data+"  ");
                    s3.pop();
                    prev = root;
                    root = null;
                }
                else
                {
                    root = root.right;
                }
            }
        }while(!s3.isEmpty());
    }
    
    public static void main(String args[])
    {
        SortedArray_To_BalancedBST sabst = new SortedArray_To_BalancedBST();
        int arr[]={1,3,5,7,9,11,13,15,17,19};
        TreeNode root = null;

        root =sabst.build_BST(arr,0,9);
        
        sabst.PreOrder(root);
        sabst.InOrder(root);
        sabst.PostOrder(root);

    }
}
