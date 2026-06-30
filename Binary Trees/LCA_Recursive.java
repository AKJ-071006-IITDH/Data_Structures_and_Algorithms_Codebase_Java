public class LCA_Recursive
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
    
    TreeNode get_lca(TreeNode root , int node1 , int node2)
    {
        if(root ==null)
        {
            return null;
        }
        if(root.data == node1 || root.data == node2)
        {
            return root;
        }

        TreeNode left_lca = get_lca(root.left,node1,node2);
        TreeNode right_lca = get_lca(root.right,node1,node2);

        if(right_lca == null)
        {
            return left_lca;
        }
        if(left_lca == null)
        {
            return right_lca;
        }
        return root;
    }
}
