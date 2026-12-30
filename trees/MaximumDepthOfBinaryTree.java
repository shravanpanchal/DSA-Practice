/******************************************************************************
 * MAXIMUM DEPTH OF BINARY TREE
 *
 * LeetCode: 104
 * Problem: Maximum Depth of Binary Tree
 * Difficulty: Easy
 *
 * Given the root of a binary tree, return its maximum depth. A binary tree's
 * maximum depth is the number of nodes along the longest path from the root node
 * down to the farthest leaf node.
 *
 * APPROACH:
 *  - Iterative (findDepthBrute):
 *     1. Return 0 immediately if `root` is null.
 *     2. Maintain two synchronized stacks: one for `TreeNode`s and one for each
 *        node's depth (`level`), starting with `(root, 1)` so every node carries
 *        its own depth across branch switches.
 *     3. Pop a node and its current level, push non-null children with `currentLevel + 1`,
 *        and update `depth = Math.max(depth, currentLevel)`.
 *
 *  - Recursive (findDepthRecursive):
 *     1. Base case: return 0 if `root` is null.
 *     2. Recursively compute the depths of the right and left subtrees.
 *     3. Return `Math.max(rightDepth, leftDepth) + 1` to include the current node.
 *
 * Time: O(n) for both approaches where n is the number of nodes in the tree
 * Space:
 *  - Iterative: O(n) worst-case (skewed tree) for explicit stacks
 *  - Recursive: O(h) where h is the height of the tree (O(n) skewed, O(log n) balanced)
 ******************************************************************************/

package trees;

import lists.TreeNode;
import java.util.Stack;

public class MaximumDepthOfBinaryTree {

	public static int findDepthBrute(TreeNode root) {

		int depth = 0;
		if (root == null) {
			return depth;
		}

		Stack<TreeNode> stack = new Stack<>();
		Stack<Integer> level = new Stack<>();

		stack.push(root);
		level.push(1);

		while (!stack.isEmpty()) {
			TreeNode node = stack.pop();
			int currentLevel = level.pop();

			if (node.right != null) {
				stack.push(node.right);
				level.push(currentLevel + 1);
			}
			if (node.left != null) {
				stack.push(node.left);
				level.push(currentLevel + 1);
			}

			depth = Math.max(depth, currentLevel);
		}

		return depth;
	}

	public static int findDepthRecursive(TreeNode root) {

		if (root == null) {
			return 0;
		}

		int rightDepth = findDepthRecursive(root.right);
		int leftDepth = findDepthRecursive(root.left);

		return Math.max(rightDepth, leftDepth) + 1;
	}

	public static void main(String[] args) {
		// Tree 1:
		//       1
		//      / \
		//     2   3
		//    /     \
		//   4       5
		TreeNode balancedDeep = new TreeNode(1);
		balancedDeep.left = new TreeNode(2);
		balancedDeep.right = new TreeNode(3);
		balancedDeep.left.left = new TreeNode(4);
		balancedDeep.right.right = new TreeNode(5);

		// Tree 2: Empty tree
		TreeNode emptyTree = null;

		// Tree 3: Left-skewed tree (1 -> 2 -> 3 -> 4)
		TreeNode skewedTree = new TreeNode(1);
		skewedTree.left = new TreeNode(2);
		skewedTree.left.left = new TreeNode(3);
		skewedTree.left.left.left = new TreeNode(4);

		System.out.println("==========================================================");
		System.out.println("              MAXIMUM DEPTH OF BINARY TREE                ");
		System.out.println("==========================================================");
		System.out.println("[Iterative Two-Stack DFS]");
		System.out.println("  Depth-3 Tree     : " + findDepthBrute(balancedDeep));
		System.out.println("  Empty Tree       : " + findDepthBrute(emptyTree));
		System.out.println("  Left-Skewed Tree : " + findDepthBrute(skewedTree));
		System.out.println("----------------------------------------------------------");
		System.out.println("[Recursive DFS]");
		System.out.println("  Depth-3 Tree     : " + findDepthRecursive(balancedDeep));
		System.out.println("  Empty Tree       : " + findDepthRecursive(emptyTree));
		System.out.println("  Left-Skewed Tree : " + findDepthRecursive(skewedTree));
		System.out.println("==========================================================");
		System.out.println("Time Complexity  : O(n) for both (n = number of nodes)");
		System.out.println("Space Complexity : O(n) iterative stack | O(h) recursive call stack");
		System.out.println("==========================================================");
	}
}