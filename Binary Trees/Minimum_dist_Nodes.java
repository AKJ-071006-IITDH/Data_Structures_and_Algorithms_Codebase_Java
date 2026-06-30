public class Minimum_dist_Nodes//no. of edges between the nodes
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

    TreeNode find_lca(TreeNode root, int node1 ,int node2)
    {
        if(root == null || root.data == node1 || root.data == node2)
        {
            return root;
        }

        TreeNode left_lca = find_lca(root.left,node1,node2);
        TreeNode right_lca = find_lca(root.right,node1,node2);

        if(left_lca == null)
        {
            return right_lca;
        }
        if(right_lca == null)
        {
            return left_lca;
        }
        return root;

    }

    int lca_dist(TreeNode lca , int node)
    {
        if(lca == null)
        {
            return -1;
        }
        if(lca.data == node)
        {
            return 0;
        }

        int left_dist = lca_dist(lca.left,node);
        int right_dist = lca_dist(lca.right,node);

        if(left_dist == -1 && right_dist ==-1)
        {
            return -1;
        }
        else if(left_dist == -1)
        {
            return right_dist+1;
        }
        else
        {
            return left_dist+1;
        }
    }

    int min_dist(TreeNode root, int node1, int node2)
    {
        TreeNode lca = find_lca(root,node1,node2);

        int dist1 = lca_dist(lca,node1);
        int dist2 = lca_dist(lca,node2);

        return dist1+dist2;
    }
}
