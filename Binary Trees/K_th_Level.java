import java.util.*;
public class K_th_Level
{
    public class TreeNode
    {
        int data;
        TreeNode left,right;

        TreeNode(int data)
        {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public class Info
    {
        TreeNode node;
        int level;

        Info(TreeNode node , int level)
        {
            this.node = node;
            this.level = level;
        }
    }

    void k_level_App1(TreeNode root, int k) // Level Order Traversal
    {
        Queue<Info> q1 = new LinkedList<>();
        Info temp;

        if(root == null)
        {
            return;
        }

        q1.add(new Info(root,1));
        while(!q1.isEmpty())
        {
            temp = q1.poll();
            if(temp.level == k)
            {
                System.out.print(temp.node.data+"  ");
            }

            if(temp.node.left !=null)
            {
                int curr_level = temp.level+1;
                q1.add(new Info(temp.node.left , curr_level));
            }

            if(temp.node.right != null)
            {
                int curr_level = temp.level+1;
                q1.add(new Info(temp.node.right , curr_level));
            }
        }
    }

    void k_level_App2(TreeNode root , int k, int curr_level)//curr_level =1 for the root
    {
        if(root!=null)
        {
            if(curr_level == k)
            {
                System.out.print(root.data+"  ");
            }
            k_level_App2(root.left, k, curr_level+1);
            k_level_App2(root.right,k,curr_level+1);
        }
    }
    
}
