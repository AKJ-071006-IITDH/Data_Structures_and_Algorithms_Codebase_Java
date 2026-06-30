//Diameter of a tree is the no. of nodes in the longest path between 2 leaves
public class Diameter_BT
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

    public class Node_Info
    {
        int dia;
        int height;
    }

    int findHeight(TreeNode root)//Height Calculated in terms of Nodes
    {
        int leftHeight, rightHeight;

        if(root == null)
        {
            return 0;
        }
        
        leftHeight = findHeight(root.leftChild);
        rightHeight = findHeight(root.rightChild);

        return (leftHeight>rightHeight)?(leftHeight+1):(rightHeight+1);
    }

    int findDiameter_App1(TreeNode root)// TC: O(n^2)
    {
        if(root==null)
        {
            return 0;
        }
        int root_dia = findHeight(root.leftChild)+findHeight(root.rightChild)+1;
        int left_dia = findDiameter_App1(root.leftChild);
        int right_dia = findDiameter_App1(root.rightChild);

        int max_sub_dia = (left_dia>right_dia)?(left_dia):(right_dia);

        return ((root_dia>max_sub_dia)?(root_dia):(max_sub_dia));
    }

    Node_Info findDiameter_App2(TreeNode root)//TC: O(n)
    {
        if(root == null)
        {
            Node_Info new_Info = new Node_Info();
            new_Info.dia =0;
            new_Info.height =0;
            return new_Info;
        }
        Node_Info left_info = findDiameter_App2(root.leftChild);
        Node_Info right_info = findDiameter_App2(root.rightChild);

        Node_Info new_Info = new Node_Info();
        int final_dia;
        int final_ht;

        int curr_dia = (left_info.height+right_info.height+1);
        if(left_info.dia > right_info.dia)
        {
            final_dia = Math.max(curr_dia,left_info.dia);
        }
        else
        {
            final_dia = Math.max(curr_dia,right_info.dia);
        }
        final_ht = Math.max(left_info.height,right_info.height)+1;

        new_Info.dia = final_dia;
        new_Info.height = final_ht;
        return new_Info;

    }
}
