package lists;


public class TreeNode {

    int val;

    TreeNode left = null;
    TreeNode right = null;


    TreeNode(int val) {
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

}