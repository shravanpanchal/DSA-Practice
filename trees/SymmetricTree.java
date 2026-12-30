/******************************************************************************
 * SYMMETRIC TREE
 *
 * LeetCode: 101
 * Problem: Symmetric Tree
 * Difficulty: Easy
 *
 * Given the root of a binary tree, check whether it is a mirror of itself
 * (i.e., symmetric around its center).
 *
 * APPROACH:
 *  - Recursive (isSymmetricRecursive):
 *     1. If `root` is null, return true.
 *     2. Delegate to `isSymmetric(root.right, root.left)` to compare mirror
 *        subtrees: if both nodes are null return true; if only one is null or
 *        values differ return false; otherwise check `(root1.right, root2.left)`
 *        and `(root1.left, root2.right)`.
 *
 *  - Iterative (isSymmetricIterative):
 *     1. If `root` is null, return true.
 *     2. Push `root.right` onto `stack1` and `root.left` onto `stack2`.
 *     3. Pop `node1` and `node2`: skip with `continue` if both are null,
 *        return false if only one is null or `node1.val != node2.val`.
 *     4. Push `node1.right`, `node1.left` onto `stack1` and `node2.left`,
 *        `node2.right` onto `stack2` (including nulls) to preserve mirror order.
 *
 * Time: O(n) for both approaches where n is the number of nodes in the tree
 * Space:
 *  - Recursive: O(h) call-stack space where h is tree height (O(n) skewed, O(log n) balanced)
 *  - Iterative: O(h) explicit stack space (O(n) worst case for a skewed tree)
 ******************************************************************************/

package trees;

import java.util.Stack;

import lists.TreeNode;

public class SymmetricTree {

	public static boolean isSymmetricRecursive(TreeNode root) {
		if (root == null) {
			return true;
		}

		return isSymmetric(root.right, root.left);
	}

	private static boolean isSymmetric(TreeNode root1, TreeNode root2) {

		if (root1 == null && root2 == null) {
			return true;
		}
		if (root1 == null || root2 == null) {
			return false;
		}
		if (root1.val != root2.val) {
			return false;
		}

		return isSymmetric(root1.right, root2.left) && isSymmetric(root1.left, root2.right);
	}

	public static boolean isSymmetricIterative(TreeNode root) {
		if (root == null) {
			return true;
		}

		Stack<TreeNode> stack1 = new Stack<>();
		Stack<TreeNode> stack2 = new Stack<>();

		stack1.push(root.right);
		stack2.push(root.left);

		while (!stack1.isEmpty() || !stack2.isEmpty()) {

			TreeNode node1 = stack1.pop();
			TreeNode node2 = stack2.pop();

			if (node1 == null && node2 == null) {
				continue;
			}
			if (node1 == null || node2 == null) {
				return false;
			}
			if (node1.val != node2.val) {
				return false;
			}

			stack1.push(node1.right);
			stack1.push(node1.left);

			stack2.push(node2.left);
			stack2.push(node2.right);
		}

		return true;
	}

	public static void main(String[] args) {
		// Tree 1: Symmetric tree (1 -> [2, 2], 2 -> [3, 4], 2 -> [4, 3])
		TreeNode symRoot = new TreeNode(1);
		symRoot.left = new TreeNode(2);
		symRoot.right = new TreeNode(2);
		symRoot.left.left = new TreeNode(3);
		symRoot.left.right = new TreeNode(4);
		symRoot.right.left = new TreeNode(4);
		symRoot.right.right = new TreeNode(3);

		// Tree 2: Asymmetric values (1 -> [2, 2], 2 -> [null, 3], 2 -> [null, 3])
		TreeNode asymValRoot = new TreeNode(1);
		asymValRoot.left = new TreeNode(2);
		asymValRoot.right = new TreeNode(2);
		asymValRoot.left.right = new TreeNode(3);
		asymValRoot.right.right = new TreeNode(3);

		// Tree 3: Single child only (1 -> left: 2, right: null)
		TreeNode singleChildRoot = new TreeNode(1);
		singleChildRoot.left = new TreeNode(2);

		System.out.println("==========================================================");
		System.out.println("                      SYMMETRIC TREE                      ");
		System.out.println("==========================================================");
		System.out.println("[Recursive]");
		System.out.println("  Symmetric Tree    : " + isSymmetricRecursive(symRoot));
		System.out.println("  Asymmetric Values : " + isSymmetricRecursive(asymValRoot));
		System.out.println("  Single Child Only : " + isSymmetricRecursive(singleChildRoot));
		System.out.println("  Null Tree         : " + isSymmetricRecursive(null));
		System.out.println("----------------------------------------------------------");
		System.out.println("[Iterative Two-Stack]");
		System.out.println("  Symmetric Tree    : " + isSymmetricIterative(symRoot));
		System.out.println("  Asymmetric Values : " + isSymmetricIterative(asymValRoot));
		System.out.println("  Single Child Only : " + isSymmetricIterative(singleChildRoot));
		System.out.println("  Null Tree         : " + isSymmetricIterative(null));
		System.out.println("==========================================================");
		System.out.println("Time Complexity  : O(n) for both (n = number of nodes)");
		System.out.println("Space Complexity : O(h) recursive call stack | O(h) iterative stacks");
		System.out.println("==========================================================");
	}
}