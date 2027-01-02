/******************************************************************************
 * BALANCED BINARY TREE
 *
 * LeetCode: 110
 * Problem: Balanced Binary Tree
 * Difficulty: Easy
 *
 * Given a binary tree, determine if it is height-balanced (for every node,
 * the heights of its left and right subtrees differ by at most 1).
 *
 * APPROACH:
 *  - Top-Down Recursive (isBalanced / height):
 *     1. If `root` is null, return true.
 *     2. Compute `leftHeight = height(root.left)` and
 *        `rightHeight = height(root.right)`.
 *     3. Check that `Math.abs(rightHeight - leftHeight) <= 1` and recursively
 *        verify `isBalanced(root.left)` and `isBalanced(root.right)` so every
 *        subtree is checked, not just the root.
 *
 * Time: O(n^2) in worst-case skewed trees because `height` is recomputed for
 *       each node across `n` nodes (O(n log n) in balanced trees)
 * Space: O(h) recursion call-stack space where h is tree height (O(n) skewed,
 *        O(log n) balanced)
 ******************************************************************************/

package trees;

import lists.TreeNode;

public class BalancedBinaryTree {

	public static boolean isBalanced(TreeNode root) {

		if (root == null) {
			return true;
		}

		int rightHeight = height(root.right);
		int leftHeight = height(root.left);

		int difference = rightHeight - leftHeight;
		if (Math.abs(difference) > 1) {
			return false;
		}

		return isBalanced(root.left) && isBalanced(root.right);
	}

	private static int height(TreeNode root) {
		if (root == null) {
			return 0;
		}

		int right = height(root.right);
		int left = height(root.left);

		return Math.max(right, left) + 1;
	}

	public static void main(String[] args) {
		// Tree 1: Balanced tree (3 -> [9, 20], 20 -> [15, 7])
		TreeNode balancedRoot = new TreeNode(3);
		balancedRoot.left = new TreeNode(9);
		balancedRoot.right = new TreeNode(20);
		balancedRoot.right.left = new TreeNode(15);
		balancedRoot.right.right = new TreeNode(7);

		// Tree 2: Deeply unbalanced subtree (1 -> [2, 2], 2 -> [3, null], 3 -> [4, null])
		TreeNode unbalancedRoot = new TreeNode(1);
		unbalancedRoot.left = new TreeNode(2);
		unbalancedRoot.right = new TreeNode(2);
		unbalancedRoot.left.left = new TreeNode(3);
		unbalancedRoot.left.left.left = new TreeNode(4);

		// Tree 3: Root children differ by 1, but left subtree is unbalanced
		TreeNode rootDiffOneUnbalanced = new TreeNode(1);
		rootDiffOneUnbalanced.left = new TreeNode(2);
		rootDiffOneUnbalanced.right = new TreeNode(3);
		rootDiffOneUnbalanced.left.left = new TreeNode(4);
		rootDiffOneUnbalanced.left.left.left = new TreeNode(5);

		System.out.println("==========================================================");
		System.out.println("                  BALANCED BINARY TREE                    ");
		System.out.println("==========================================================");
		System.out.println("[Top-Down Recursive]");
		System.out.println("  Balanced Tree           : " + isBalanced(balancedRoot));
		System.out.println("  Unbalanced Tree         : " + isBalanced(unbalancedRoot));
		System.out.println("  Subtree Unbalanced (1)  : " + isBalanced(rootDiffOneUnbalanced));
		System.out.println("  Null Tree               : " + isBalanced(null));
		System.out.println("==========================================================");
		System.out.println("Time Complexity  : O(n^2) worst case | O(n log n) balanced");
		System.out.println("Space Complexity : O(h) recursion call stack");
		System.out.println("==========================================================");
	}
}