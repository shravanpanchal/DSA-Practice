/******************************************************************************
 * SAME TREE
 *
 * LeetCode: 100
 * Problem: Same Tree
 * Difficulty: Easy
 *
 * Given the roots of two binary trees `p` and `q`, write a function to check if
 * they are the same or not. Two binary trees are considered the same if they are
 * structurally identical, and the nodes have the same value.
 *
 * APPROACH:
 *  - Recursive (isSameRecursive):
 *     1. If both nodes are null, return true.
 *     2. If only one node is null or their values differ, return false.
 *     3. Recursively verify that both right subtrees and left subtrees match.
 *
 *  - Iterative (isSameIterative):
 *     1. Push `root1` and `root2` onto two parallel stacks.
 *     2. Pop a node from each stack: skip with `continue` if both are null,
 *        return false if only one is null or their values differ.
 *     3. Push non-null right and left children onto their respective stacks
 *        until both stacks are empty, then return true.
 *
 * Time: O(n) for both approaches where n is the number of nodes in the smaller tree
 * Space:
 *  - Recursive: O(h) where h is the height of the tree (O(n) skewed, O(log n) balanced)
 *  - Iterative: O(h) explicit stack space (O(n) worst case for a skewed tree)
 ******************************************************************************/

package trees;

import lists.TreeNode;
import java.util.Stack;

public class SameTree {

	public static boolean isSameRecursive(TreeNode root1, TreeNode root2) {

		if (root1 == null && root2 == null) {
			return true;
		}
		if (root1 == null || root2 == null) {
			return false;
		}
		if (root1.val != root2.val) {
			return false;
		}

		return isSameRecursive(root1.right, root2.right) && isSameRecursive(root1.left, root2.left);
	}

	public static boolean isSameIterative(TreeNode root1, TreeNode root2) {

		Stack<TreeNode> stack1 = new Stack<>();
		Stack<TreeNode> stack2 = new Stack<>();

		stack1.push(root1);
		stack2.push(root2);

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
			
			stack2.push(node2.right);
			stack2.push(node2.left);
		}

		return true;
	}

	public static void main(String[] args) {
		// Pair 1: Identical trees (1 -> 2, 3)
		TreeNode sameA1 = new TreeNode(1);
		sameA1.left = new TreeNode(2);
		sameA1.right = new TreeNode(3);

		TreeNode sameA2 = new TreeNode(1);
		sameA2.left = new TreeNode(2);
		sameA2.right = new TreeNode(3);

		// Pair 2: Different structure (1 -> 2 vs 1 -> null, 2)
		TreeNode diffShape1 = new TreeNode(1);
		diffShape1.left = new TreeNode(2);

		TreeNode diffShape2 = new TreeNode(1);
		diffShape2.right = new TreeNode(2);

		// Pair 3: Different values (1 -> 2, 1 vs 1 -> 1, 2)
		TreeNode diffVal1 = new TreeNode(1);
		diffVal1.left = new TreeNode(2);
		diffVal1.right = new TreeNode(1);

		TreeNode diffVal2 = new TreeNode(1);
		diffVal2.left = new TreeNode(1);
		diffVal2.right = new TreeNode(2);

		System.out.println("==========================================================");
		System.out.println("                        SAME TREE                         ");
		System.out.println("==========================================================");
		System.out.println("[Recursive]");
		System.out.println("  Identical Trees   : " + isSameRecursive(sameA1, sameA2));
		System.out.println("  Different Shape   : " + isSameRecursive(diffShape1, diffShape2));
		System.out.println("  Different Values  : " + isSameRecursive(diffVal1, diffVal2));
		System.out.println("  Both Null         : " + isSameRecursive(null, null));
		System.out.println("----------------------------------------------------------");
		System.out.println("[Iterative Two-Stack]");
		System.out.println("  Identical Trees   : " + isSameIterative(sameA1, sameA2));
		System.out.println("  Different Shape   : " + isSameIterative(diffShape1, diffShape2));
		System.out.println("  Different Values  : " + isSameIterative(diffVal1, diffVal2));
		System.out.println("  Both Null         : " + isSameIterative(null, null));
		System.out.println("==========================================================");
		System.out.println("Time Complexity  : O(n) for both (n = nodes in smaller tree)");
		System.out.println("Space Complexity : O(h) recursive call stack | O(h) iterative stacks");
		System.out.println("==========================================================");
	}
}