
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


    // ============================================================
    // APPROACH 1: RECURSION (REVERSE PREORDER)
    //
    // 1. Initialize prev as null.
    // 2. Process right subtree first.
    // 3. Process left subtree.
    // 4. Set root.left to null.
    // 5. Connect root.right to prev.
    // 6. Update prev to root.
    //
    // Traversal: Right -> Left -> Root
    //
    // Time: O(n) | Space: O(h)
    // ============================================================


    public static void flattenRecursiveReversePreorder(
        TreeNode root) {

        // Stores previously processed node

        TreeNode[] prev = new TreeNode[1];

        flatten(root, prev);
    }


    private static void flatten(
        TreeNode root, TreeNode[] prev) {

        if (root == null) {
            return;
        }

        flatten(root.right, prev);

        flatten(root.left, prev);

        // Connect current node

        root.left = null;

        root.right = prev[0];

        prev[0] = root;
    }



    // ============================================================
    // APPROACH 2: ITERATION (STACK)
    //
    // 1. Push root into the stack.
    // 2. Pop the current node.
    // 3. Connect previous node to current.
    // 4. Push right child first.
    // 5. Push left child second.
    // 6. Update prev to current.
    // 7. Set the last node's left and right to null.
    //
    // Traversal: Root -> Left -> Right
    //
    // Time: O(n) | Space: O(n)
    // ============================================================


    public static void flattenStack(TreeNode root) {

        if (root == null) {
            return;
        }

        Stack<TreeNode> st = new Stack<>();

        st.push(root);

        TreeNode prev = null;


        while (!st.isEmpty()) {

            TreeNode curr = st.pop();

            // Connect previous node

            if (prev != null) {

                prev.left = null;

                prev.right = curr;
            }

            // Push right first so left is processed first

            if (curr.right != null) {
                st.push(curr.right);
            }

            if (curr.left != null) {
                st.push(curr.left);
            }

            prev = curr;
        }


        // Terminate flattened list

        prev.left = null;

        prev.right = null;
    }



    // ============================================================
    // APPROACH 3: MORRIS TRAVERSAL
    //
    // 1. Start from root.
    // 2. If current has a left child:
    //    a. Find the rightmost node of left subtree.
    //    b. Connect it to current.right.
    //    c. Move current.left to current.right.
    //    d. Set current.left to null.
    // 3. Move current to current.right.
    //
    // Traversal: Root -> Left -> Right
    //
    // Time: O(n) | Space: O(1)
    // ============================================================


    public static void flattenMorrisTraversal(TreeNode root) {

        TreeNode curr = root;

        while (curr != null) {

            if (curr.left != null) {

                // Find rightmost node of left subtree

                TreeNode prev = curr.left;

                while (prev.right != null) {
                    prev = prev.right;
                }

                // Attach original right subtree

                prev.right = curr.right;

                // Move left subtree to right

                curr.right = curr.left;

                curr.left = null;
            }

            curr = curr.right;
        }
    }



    // ============================================================
    // APPROACH 4: RECURSION (PREORDER WITH TAIL)
    //
    // 1. Store original left and right subtrees.
    // 2. Recursively flatten both subtrees.
    // 3. Connect root to flattened left subtree.
    // 4. Connect left tail to flattened right subtree.
    // 5. Return the final tail of current subtree.
    //
    // Traversal: Root -> Left -> Right
    //
    // Time: O(n) | Space: O(h)
    // ============================================================


    public static TreeNode flattenPreorderWithTail(TreeNode root) {

        if (root == null) {
            return null;
        }


        // Save original subtrees

        TreeNode left = root.left;

        TreeNode right = root.right;


        // Flatten both subtrees and get their tails

        TreeNode leftTail = flattenPreorderWithTail(left);

        TreeNode rightTail = flattenPreorderWithTail(right);


        // Connect flattened left subtree

        if (left != null) {

            root.right = left;

            root.left = null;

            // Connect left tail to right subtree

            leftTail.right = right;
        }


        // Ensure left pointer is null

        root.left = null;


        // Return final tail

        if (rightTail != null) {
            return rightTail;
        }

        if (leftTail != null) {
            return leftTail;
        }

        return root;
    }



    // ============================================================
    // MAIN METHOD
    // ============================================================


    public static void main(String[] args) {

        // Create original binary tree

        TreeNode original = new TreeNode(1);

        original.left = new TreeNode(2);
        original.right = new TreeNode(5);

        original.left.left = new TreeNode(3);
        original.left.right = new TreeNode(4);

        original.right.right = new TreeNode(6);


        // Create separate copies

        TreeNode recursiveRoot = TreeNode.copyTree(original);

        TreeNode stackRoot = TreeNode.copyTree(original);

        TreeNode morrisRoot = TreeNode.copyTree(original);

        TreeNode tailRoot = TreeNode.copyTree(original);


        // Print original tree

        System.out.println("ORIGINAL TREE");

        System.out.print("Preorder: ");

        TreeNode.printPreorder(original);

        System.out.println("\n");


        // Approach 1: Recursion (Reverse Preorder)

        System.out.println("APPROACH 1: RECURSION (REVERSE PREORDER)");

        flattenRecursiveReversePreorder(recursiveRoot);

        TreeNode.printFlattenedList(recursiveRoot);

        System.out.println("Time Complexity: O(n)");

        System.out.println("Space Complexity: O(h)\n");


        // Approach 2: Stack

        System.out.println("APPROACH 2: ITERATION (STACK)");

        flattenStack(stackRoot);

        TreeNode.printFlattenedList(stackRoot);

        System.out.println("Time Complexity: O(n)");

        System.out.println("Space Complexity: O(n)\n");


        // Approach 3: Morris Traversal

        System.out.println("APPROACH 3: MORRIS TRAVERSAL");

        flattenMorrisTraversal(morrisRoot);

        TreeNode.printFlattenedList(morrisRoot);

        System.out.println("Time Complexity: O(n)");

        System.out.println("Space Complexity: O(1)\n");


        // Approach 4: Preorder with Tail

        System.out.println("APPROACH 4: RECURSION (PREORDER WITH TAIL)");

        flattenPreorderWithTail(tailRoot);

        TreeNode.printFlattenedList(tailRoot);

        System.out.println("Time Complexity: O(n)");

        System.out.println("Space Complexity: O(h)\n");


        // Verify all approaches

        System.out.println("VERIFICATION");

        System.out.println(
            "Recursion and Stack: " +
            TreeNode.areEqual(recursiveRoot, stackRoot)
        );

        System.out.println(
            "Stack and Morris: " +
            TreeNode.areEqual(stackRoot, morrisRoot)
        );

        System.out.println(
            "Morris and Preorder with Tail: " +
            TreeNode.areEqual(morrisRoot, tailRoot)
        );

    }

}
