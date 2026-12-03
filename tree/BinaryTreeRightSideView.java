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

    List<Integer> answer = new ArrayList<>();
    int max_depth=0;

    public List<Integer> rightSideView(TreeNode root) {
       //root right left 순으로 순회한다. right의 가장 깊은 depth를 저장해두고 그 depth보다 깊은 left 트리를 읽는다.
       //단 그 depth에 right node가 있으면 right node를 읽는다. 즉 right node가 null이고 left node가 있으면 그걸 읽음
        checkTreeNode(root, 1);
        return answer;
    }

    public void checkTreeNode(TreeNode root, int n) {
        //termination
        if (root == null) return;

        if (n > max_depth) {
            answer.add(root.val); //처음 본 깊이면 넣기
            max_depth = n; //갱신
        }

        checkTreeNode(root.right, n+1);
        checkTreeNode(root.left, n+1);
    }
}
