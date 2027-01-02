/******************************************************************************
 * INVERT BINARY TREE
 *
 * LeetCode: 226
 * Problem: Invert Binary Tree
 * Difficulty: Easy
 *
 * Given the root of a binary tree, invert the tree (mirror it by swapping
 * the left and right children of every node) and return its root.
 *
 * APPROACH:
 *  - Recursive (invertBinaryTree / swap):
 *     1. If `node` is null or a leaf (`node.left == null && node.right == null`),
 *        return.
 *     2. Swap `node.left` and `node.right` using a temporary reference.
 *     3. Recursively swap non-null `node.right` and `node.left` subtrees.
 *
 *  - Iterative (invertBinaryTreeIterative):
 *     1. If `root` is null, return `root`.
 *     2. Push `root` onto a `Stack<TreeNode>`.
 *     3. While the stack is not empty, pop `node`, swap `node.left` and
 *        `node.right`, and push non-null `node.right` and `node.left` children.
 *     4. Return `root`.
 *
 * Time: O(n) for both approaches where n is the number of nodes in the tree
 * Space:
 *  - Recursive: O(h) call-stack space where h is tree height (O(n) skewed, O(log n) balanced)
 *  - Iterative: O(h) explicit stack space (O(n) worst case for a skewed tree)
 ******************************************************************************/

package trees;

import java.util.Stack;

import lists.TreeNode;

public class InvertBinaryTree {

	public static TreeNode invertBinaryTree(TreeNode root) {

		swap(root);
		return root;
	}

	private static void swap(TreeNode node) {

		if (node == null) {
			return;
		}

		if (node.right == null && node.left == null) {
			return;
		}

		TreeNode temp;

		temp = node.right;
		node.right = node.left;
		node.left = temp;

		if (node.right != null) swap(node.right);
		if (node.left != null) swap(node.left);

	}

	public static TreeNode invertBinaryTreeIterative(TreeNode root) {

		if (root == null) {
			return root;
		}

		Stack<TreeNode> stack = new Stack<>();

		stack.push(root);

		while (!stack.isEmpty()) {
			TreeNode node = stack.pop();

			TreeNode temp = node.right;
			node.right = node.left;
			node.left = temp;

			if (node.right != null) stack.push(node.right);
			if (node.left != null) stack.push(node.left);
		}

		return root;
	}

	public static void main(String[] args) {
		// Tree 1: Standard tree (4 -> [2, 7], 2 -> [1, 3], 7 -> [6, 9])
		TreeNode tree1 = new TreeNode(4);
		tree1.left = new TreeNode(2);
		tree1.right = new TreeNode(7);
		tree1.left.left = new TreeNode(1);
		tree1.left.right = new TreeNode(3);
		tree1.right.left = new TreeNode(6);
		tree1.right.right = new TreeNode(9);

		// Tree 2: Asymmetric/unbalanced tree (1 -> [2, 3], 2 -> [4, null])
		TreeNode tree2 = new TreeNode(1);
		tree2.left = new TreeNode(2);
		tree2.right = new TreeNode(3);
		tree2.left.left = new TreeNode(4);

		// Tree 3: Single node (1)
		TreeNode singleNode = new TreeNode(1);

		System.out.println("==========================================================");
		System.out.println("                   INVERT BINARY TREE                     ");
		System.out.println("==========================================================");
		System.out.println("[Recursive]");
		System.out.println("  Standard Tree Root  : " + invertBinaryTree(tree1).val);
		System.out.println("  Unbalanced Tree Root: " + invertBinaryTree(tree2).val);
		System.out.println("  Single Node Root    : " + invertBinaryTree(singleNode).val);
		System.out.println("  Null Tree           : " + invertBinaryTree(null));
		System.out.println("----------------------------------------------------------");
		System.out.println("[Iterative Stack]");
		System.out.println("  Standard Tree Root  : " + invertBinaryTreeIterative(tree1).val);
		System.out.println("  Unbalanced Tree Root: " + invertBinaryTreeIterative(tree2).val);
		System.out.println("  Single Node Root    : " + invertBinaryTreeIterative(singleNode).val);
		System.out.println("  Null Tree           : " + invertBinaryTreeIterative(null));
		System.out.println("==========================================================");
		System.out.println("Time Complexity  : O(n) for both (n = number of nodes)");
		System.out.println("Space Complexity : O(h) recursive call stack | O(h) iterative stack");
		System.out.println("==========================================================");
	}
}