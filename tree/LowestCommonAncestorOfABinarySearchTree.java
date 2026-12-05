/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    int val;

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        //DFS 
        //p , q가 root보다 작으면 Left, 크면 right 순회 
        return checkBST(root,p,q);
    }

    public TreeNode checkBST(TreeNode root, TreeNode p, TreeNode q) {
        //termination
        if (root == null) return null;
        //root의 val이 p < root < q 이거나 q < root < p 이면 바로 반환
        //root의 val이 가장 작으면 
        int max = Math.max(p.val,q.val);
        int min = Math.min(p.val,q.val);

        if (root.val >= min && root.val <= max) return root;
        else if (root.val > max) return checkBST(root.left, p, q);
        else return checkBST(root.right, p, q);
    }
}
