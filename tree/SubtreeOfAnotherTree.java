/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        //tree에 subroot가 있으면 return true
        //dfs, 전위순회로 훑기, O(n), O(h)
        return checkTree(root, subRoot);
    }

    public boolean isSameTree(TreeNode root, TreeNode subRoot) { //같은지 판별. 다르면 바로 false
        if (root == null && subRoot == null) return true;
        if (root == null || subRoot == null) return false;
        if (root.val != subRoot.val) return false;

        return (isSameTree(root.left, subRoot.left) && isSameTree(root.right, subRoot.right));
    }

    public boolean checkTree(TreeNode root, TreeNode subRoot) { //재귀로 훑음
        if (root == null) return false;
        if (isSameTree(root, subRoot)) return true;

        return (checkTree(root.left, subRoot) || checkTree(root.right, subRoot));
    }
    

}
