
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

import java.util.Stack;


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


    /*
     * APPROACH 2: ITERATION (STACK)
     *
     * Traversal:
     * Root -> Left -> Right
     *
     * Steps:
     * 1. Push root into the stack.
     * 2. Pop the current node.
     * 3. Connect the previous node to current.
     * 4. Push right child first.
     * 5. Push left child second.
     * 6. Update prev to current.
     * 7. Set the last node's left and right to null.
     *
     * Time:
     * O(N)
     *
     * Space:
     * O(N)
     *
     * Stack stores nodes during traversal.
     */

    public static void flattenStack(TreeNode root) {

        // Handle empty tree

        if (root == null) {
            return;
        }


        // Initialize stack and previous node

        Stack<TreeNode> st = new Stack<>();

        st.push(root);

        TreeNode prev = null;


        while (!st.isEmpty()) {

            // Process current node

            TreeNode curr = st.pop();


            // Connect previous node

            if (prev != null) {

                prev.left = null;

                prev.right = curr;
            }


            // Push right before left

            if (curr.right != null) {
                st.push(curr.right);
            }

            if (curr.left != null) {
                st.push(curr.left);
            }


            // Update previous node

            prev = curr;
        }


        // Terminate flattened list

        prev.left = null;

        prev.right = null;
    }


    /*
     * MAIN METHOD
     */

    public static void main(String[] args) {


        // Create original binary tree

        TreeNode original = new TreeNode(1);

        original.left = new TreeNode(2);
        original.right = new TreeNode(5);

        original.left.left = new TreeNode(3);
        original.left.right = new TreeNode(4);

        original.right.right = new TreeNode(6);


        // Create separate copies for both approaches

        TreeNode recursiveRoot = TreeNode.copyTree(original);

        TreeNode stackRoot = TreeNode.copyTree(original);


        // Print original tree

        System.out.println("ORIGINAL TREE");

        System.out.print("Preorder: ");

        TreeNode.printPreorder(original);

        System.out.println("\n");


        // Approach 1: Recursion

        flattenRecursiveReversePreorder(recursiveRoot);

        System.out.println("APPROACH 1: RECURSION (REVERSE PREORDER)");

        TreeNode.printFlattenedList(recursiveRoot);

        System.out.println("Time Complexity: O(N)");

        System.out.println("Space Complexity: O(H)\n");


        // Approach 2: Iteration using Stack

        flattenStack(stackRoot);

        System.out.println("APPROACH 2: ITERATION (STACK)");

        TreeNode.printFlattenedList(stackRoot);

        System.out.println("Time Complexity: O(N)");

        System.out.println("Space Complexity: O(N)\n");


        // Verify both approaches

        System.out.println("VERIFICATION");

        System.out.println(
            "Both approaches produce same result: " +
            TreeNode.areEqual(recursiveRoot, stackRoot)
        );

    }

}
