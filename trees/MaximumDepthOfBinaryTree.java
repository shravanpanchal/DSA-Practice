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
 *  1. Return 0 immediately if `root` is null.
 *  2. Maintain two synchronized stacks: one for `TreeNode`s and one for each
 *     node's depth (`level`), starting with `(root, 1)` so every node carries
 *     its own depth across branch switches.
 *  3. Pop a node and its current level, push non-null children with `currentLevel + 1`,
 *     and update `depth = Math.max(depth, currentLevel)`.
 *
 * Time: O(n) where n is the number of nodes in the tree
 * Space: O(n) in the worst case (skewed tree) for the stacks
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

		int depthBalanced = findDepthBrute(balancedDeep);
		int depthEmpty = findDepthBrute(emptyTree);
		int depthSkewed = findDepthBrute(skewedTree);

		System.out.println("===================================================");
		System.out.println("           MAXIMUM DEPTH OF BINARY TREE            ");
		System.out.println("===================================================");
		System.out.println("Balanced/Symmetric Depth-3 Tree : " + depthBalanced);
		System.out.println("Empty Tree                      : " + depthEmpty);
		System.out.println("Left-Skewed Tree                : " + depthSkewed);
		System.out.println("===================================================");
		System.out.println("Time Complexity  : O(n) (n = number of nodes)");
		System.out.println("Space Complexity : O(n) worst-case stack height");
		System.out.println("===================================================");
	}
}