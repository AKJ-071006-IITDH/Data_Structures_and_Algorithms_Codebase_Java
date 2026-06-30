import java.util.*;
public class LowestCommonAncestor
{
    public class TreeNode
    {
        int data;
        TreeNode left , right;

        TreeNode(int data)
        {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    TreeNode getNode(TreeNode root,int data)
    {
        if(root!=null)
        {
            if(root.data == data)
            {
                return root;
            }
            TreeNode leftResult = getNode(root.left, data);
            if(leftResult != null)
            {
                return leftResult;
            }
            TreeNode rightResult = getNode(root.right, data);
            if(rightResult != null)
            {
                return rightResult;
            }
        }
        return null;
    }
    boolean get_Path(TreeNode root , TreeNode node , ArrayList<Integer> path)
    {
        if(root == null)
        {
            return false;
        }
        path.add(root.data);

        if(root.data == node.data)
        {
            return true;
        }

        boolean foundLeft = get_Path(root.left,node,path);
        boolean foundRight = get_Path(root.right,node,path);

        if(foundLeft || foundRight)
        {
            return true;
        }
        path.remove(path.size()-1);
        return false;
    }

    int get_lca(TreeNode root , int node1, int node2)
    {
        ArrayList<Integer> path1 = new ArrayList<>();
        ArrayList<Integer> path2 = new ArrayList<>();

        TreeNode n1 = getNode(root,node1);
        TreeNode n2 = getNode(root,node2);
        get_Path(root,n1,path1);
        get_Path(root,n2,path2);

        int idx=0;
        for( ;idx< Math.min(path1.size(),path2.size());idx++)
        {
            if(path1.get(idx)!=path2.get(idx))
            {
                break;
            }
        }
        return path1.get(idx-1);
    }
}
