
/*
 * FLATTEN BINARY TREE TO LINKED LIST
 *
 * Given the root of a binary tree, flatten the tree
 * into a linked list in-place.
 *
 * The linked list must follow the same order as
 * the PREORDER traversal of the binary tree.
 *
 * Preorder:
 * Root -> Left -> Right
 *
 * Requirements:
 * 1. Flatten the binary tree into a linked list.
 * 2. Use right pointers as next pointers.
 * 3. Set all left pointers to null.
 * 4. Preserve preorder traversal order.
 * 5. Modify the original tree in-place.
 *
 * Example:
 *
 * Input:
 *
 *          1
 *         / \
 *        2   5
 *       / \   \
 *      3   4   6
 *
 * Output:
 *
 * 1 -> 2 -> 3 -> 4 -> 5 -> 6
 *
 * All left pointers must be null.
 */

package lists;


public class FlattenBinaryTreeToLinkedList {


    /*
     * APPROACH 1: RECURSION (REVERSE PREORDER)
     *
     * Traversal:
     * Right -> Left -> Root
     *
     * Steps:
     * 1. Initialize prev as null.
     * 2. Process right and left subtrees.
     * 3. Set root.left to null.
     * 4. Connect root.right to prev.
     * 5. Update prev to root.
     *
     * Time:
     * O(N)
     *
     * Space:
     * O(H)
     *
     * H = Height of the tree.
     */

    public static void flattenRecursiveReversePreorder(
        TreeNode root) {

        // Previous processed node

        TreeNode[] prev = new TreeNode[1];

        flatten(root, prev);
    }


    private static void flatten(
        TreeNode root, TreeNode[] prev) {

        // Base case

        if (root == null) {
            return;
        }


        // Reverse preorder: Right -> Left -> Root

        flatten(root.right, prev);

        flatten(root.left, prev);


        // Connect current node

        root.left = null;

        root.right = prev[0];

        prev[0] = root;
    }



    public static void main(String[] args) {


        // Create binary tree

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(5);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);

        root.right.right = new TreeNode(6);


        // Print original tree

        System.out.println("ORIGINAL TREE");

        System.out.print("Preorder: ");

        TreeNode.printPreorder(root);

        System.out.println("\n");


        // Flatten binary tree

        flattenRecursiveReversePreorder(root);


        // Print flattened linked list

        System.out.println("APPROACH 1: RECURSION (REVERSE PREORDER)");

        TreeNode.printFlattenedList(root);


        System.out.println("Time Complexity: O(N)");

        System.out.println("Space Complexity: O(H)");

    }

}
