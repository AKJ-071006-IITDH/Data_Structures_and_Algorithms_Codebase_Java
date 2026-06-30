public class Size_BST_In_BT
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

    public class Node_Info
    {
        boolean isBST;
        int size;
        int min , max;

        Node_Info(boolean isBST , int size , int min , int max)
        {
            this.isBST = isBST;
            this.size = size;
            this.min = min;
            this.max = max;
        }
    }

    public static int maxBST=0;

    public Node_Info largest_bst(TreeNode root)
    {
        if(root==null)
        {
            return new Node_Info(true,0,Integer.MAX_VALUE,Integer.MIN_VALUE);
        }
        
        Node_Info left_info = largest_bst(root.left);
        Node_Info right_info = largest_bst(root.right);

        int size = left_info.size + right_info.size +1;
        int min = Math.min(root.data, left_info.min);
        int max = Math.max(root.data, right_info.max);

        if(left_info.isBST && right_info.isBST && (root.data > left_info.max) && (root.data < right_info.min))
        {   
            maxBST = Math.max(maxBST, size);
            return new Node_Info(true, size, min, max);
        }
        return new Node_Info(false,size,Integer.MIN_VALUE,Integer.MAX_VALUE);
    }

// Tree:
//         10
//        /  \
//       5    15
//      / \     \
//     1   8     7

public static void main(String[] args)
{
    Size_BST_In_BT tree = new Size_BST_In_BT();

    TreeNode root = tree.new TreeNode(10);
    root.left = tree.new TreeNode(5);
    root.right = tree.new TreeNode(15);
    root.left.left = tree.new TreeNode(1);
    root.left.right = tree.new TreeNode(8);
    root.right.right = tree.new TreeNode(7);  // 7 violates BST rule for 15

    tree.maxBST = 0;
    tree.largest_bst(root);

    System.out.println("Size of Largest BST is: " + tree.maxBST);
}

}
