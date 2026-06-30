import java.util.*;
public class Kth_Ancestor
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

    boolean find_path(TreeNode root , int node , ArrayList<Integer> path)
    {
        if(root == null)
        {
            return false;
        }
        path.add(root.data);

        if(root.data == node)
        {
            return true;
        }

        boolean foundLeft = find_path(root.left,node,path);
        boolean foundRight = find_path(root.right,node,path);

        if(foundLeft || foundRight)
        {
            return true;
        }
        path.remove(path.size()-1);
        return false;

    }
    
    int find_Kth_Ancestor(TreeNode root, int node, int k)
    {
        ArrayList<Integer> path = new ArrayList<>();

        if(!find_path(root,node,path))
        {
            return -99;
        }

        int idx = path.size()-k-1;

        if(idx>=0)
        {
            return path.get(idx);
        }
        return -99;

    }



    int find_Kth_Ancestor_App2(TreeNode root, int node,int k)
    {
        if(root == null)
        {
            return -1;
        }
        if(root.data == node)
        {
            return 0;
        }

        int leftDist = find_Kth_Ancestor_App2(root.left, node, k);
        int rightDist = find_Kth_Ancestor_App2(root.right, node, k);

        if(leftDist == -1 && rightDist ==-1)
        {
            return -1;
        }

        int max_dist = Math.max(leftDist,rightDist);

        if(max_dist+1 == k)
        {
            System.out.println(root.data);
        }
        return max_dist+1;
        // else if(leftDist ==-1)
        // {
        //     if(rightDist+1 == k)
        //     {
        //         System.out.println("The Kth Ancestor is "+root.data);
        //     }
        //     return rightDist+1;
        // }
        // else
        // {
        //     if(leftDist+1 == k)
        //     {
        //         System.out.println("The Kth Ancestor is "+root.data);
        //     }
        //     return leftDist+1;
        // }
    }
}
