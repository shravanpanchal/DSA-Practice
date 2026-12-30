package lists;


public class TreeNode {

    public int val;

    public TreeNode left = null;
    public TreeNode right = null;


    public TreeNode(int val) {
        this.val = val;
    }


    
     // HELPER: PRINT PREORDER
     

    public static void printPreorder(TreeNode root) {

        if (root == null) {
            return;
        }

        System.out.print(root.val + " ");

        printPreorder(root.left);

        printPreorder(root.right);
    }


    
      //HELPER: PRINT FLATTENED LINKED LIST
    

    public static void printFlattenedList(TreeNode root) {

        TreeNode curr = root;

        while (curr != null) {

            System.out.print(curr.val);

            if (curr.right != null) {
                System.out.print(" -> ");
            }

            curr = curr.right;
        }

        System.out.println();
    }
    public static TreeNode copyTree(TreeNode root) {

        if (root == null) return null;

        TreeNode copy = new TreeNode(root.val);

        copy.left = copyTree(root.left);
        copy.right = copyTree(root.right);

        return copy;
    }


    public static boolean areEqual(TreeNode root1, TreeNode root2) {

        if (root1 == null && root2 == null) return true;

        if (root1 == null || root2 == null) return false;

        return root1.val == root2.val
            && areEqual(root1.left, root2.left)
            && areEqual(root1.right, root2.right);
    }

}
