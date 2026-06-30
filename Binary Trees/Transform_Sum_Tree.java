// each node = sum of left and right subtree
public class Transform_Sum_Tree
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

    int transform_To_Sum(TreeNode root)
    {
        if(root == null)
        {
            return 0;
        }
        int leftsubtree_sum = transform_To_Sum(root.left);
        int rightsubtree_sum = transform_To_Sum(root.right);

        int data = root.data;

        root.data = leftsubtree_sum+rightsubtree_sum;
        return data+leftsubtree_sum+rightsubtree_sum;
    }

    public static void main(String[] args)
{
    Transform_Sum_Tree tree = new Transform_Sum_Tree();
    TreeNode root = tree.new TreeNode(10);
    root.left = tree.new TreeNode(-2);
    root.right = tree.new TreeNode(6);
    root.left.left = tree.new TreeNode(8);
    root.left.right = tree.new TreeNode(-4);
    root.right.left = tree.new TreeNode(7);
    root.right.right = tree.new TreeNode(5);

    tree.transform_To_Sum(root);
    tree.printInOrder(root);  // Optional: to see the updated values
}

void printInOrder(TreeNode root)
{
    if (root == null) return;
    printInOrder(root.left);
    System.out.print(root.data + " ");
    printInOrder(root.right);
}

}
