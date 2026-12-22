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

    int rank = 1;

    public int kthSmallest(TreeNode root, int k) {
        //k번째로 작은 숫자를 구하기
        //재귀함수, left root right 순으로
        return visitTree(root, k);
    }

    public int visitTree(TreeNode root, int k) {
        if (root == null) return -1;

        int left = visitTree(root.left, k);
        if (left != -1) return left;        // 왼쪽에서 찾았으면 그대로 위로

        if (rank == k) return root.val;     // 지금 노드가 k번째
        rank++;                             // 아니면 세고 넘어감

        return visitTree(root.right, k);    // 오른쪽 결과를 그대로 위로
    }
}
