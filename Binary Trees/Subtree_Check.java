public class Subtree_Check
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

    boolean isSameTree(TreeNode root , TreeNode sub_root)
    {
        if(root == null && sub_root == null)
        {
            return true;
        }
        else if(root==null || sub_root == null || root.data != sub_root.data)
        {
            return false;
        }

        if(!isSameTree(root.leftChild, sub_root.leftChild))
        {
            return false;
        }
        if(!isSameTree(root.rightChild,sub_root.rightChild))
        {
            return false;
        }
        return true;
    } 

    boolean isSubtree(TreeNode root , TreeNode sub_root)
    {
        if(root==null)
        {
            return false;
        }
        if(sub_root == null)
        {
            return true;
        }
        if(root.data == sub_root.data)
        {
            if(isSameTree(root,sub_root))
            {
                return true;
            }
        }
        return (isSubtree(root.leftChild,sub_root) || isSubtree(root.rightChild,sub_root));
    }

  public static void main(String[] args) {
    Subtree_Check tree = new Subtree_Check();

    // Test Case 1
    TreeNode root1 = tree.new TreeNode(1);
    root1.leftChild = tree.new TreeNode(2);
    root1.rightChild = tree.new TreeNode(3);
    root1.leftChild.leftChild = tree.new TreeNode(4);
    root1.leftChild.rightChild = tree.new TreeNode(5);
    TreeNode subRoot1 = tree.new TreeNode(2);
    subRoot1.leftChild = tree.new TreeNode(4);
    subRoot1.rightChild = tree.new TreeNode(5);
    System.out.println("Test 1: " + tree.isSubtree(root1, subRoot1)); // true

    // Test Case 2
    TreeNode root2 = tree.new TreeNode(1);
    root2.leftChild = tree.new TreeNode(2);
    root2.rightChild = tree.new TreeNode(3);
    TreeNode subRoot2 = tree.new TreeNode(4);
    System.out.println("Test 2: " + tree.isSubtree(root2, subRoot2)); // false

    // Test Case 3
    TreeNode root3 = tree.new TreeNode(1);
    root3.leftChild = tree.new TreeNode(2);
    root3.rightChild = tree.new TreeNode(3);
    root3.leftChild.leftChild = tree.new TreeNode(4);
    root3.leftChild.rightChild = tree.new TreeNode(5);
    TreeNode subRoot3 = tree.new TreeNode(2);
    subRoot3.leftChild = tree.new TreeNode(4);
    subRoot3.rightChild = tree.new TreeNode(6); // mismatch
    System.out.println("Test 3: " + tree.isSubtree(root3, subRoot3)); // false

    // Test Case 4
    TreeNode root4 = tree.new TreeNode(1);
    root4.leftChild = tree.new TreeNode(2);
    root4.rightChild = tree.new TreeNode(3);
    System.out.println("Test 4: " + tree.isSubtree(root4, root4)); // true

    // Test Case 5
    TreeNode root5 = null;
    TreeNode subRoot5 = null;
    System.out.println("Test 5: " + tree.isSubtree(root5, subRoot5)); // false (in your logic)

    // Test Case 6
    TreeNode root6 = tree.new TreeNode(1);
    TreeNode subRoot6 = null;
    System.out.println("Test 6: " + tree.isSubtree(root6, subRoot6)); // ideally true, but your code returns false
}


}
