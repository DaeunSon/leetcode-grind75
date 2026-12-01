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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        //p,q를 가지고 있는 가장 낮은 노드. 공통 조상 노드 val을 반환해라
        //DFS 로 구현, root가 p/q보다 작으면 오른쪽 자식 노드로, p/q보다 크면 왼쪽 자식 노드로
        //root를 가장 마지막에 봐야함 후위순회
        return checkTreeNode(root, p, q);
    }

    public TreeNode checkTreeNode(TreeNode root, TreeNode p, TreeNode q){
        //termination
        // if (root == null) return root;
        //p,q가 모두 root보다 작을때 -> left로 내려감
        //p,q가 모두 root보다 클때 -> right로 내려감
        //p,q둘중 하나가 root보다 클때 -> root가 답

        if (p.val < root.val && q.val < root.val) {
            return checkTreeNode(root.left, p,q);
        }

        else if (p.val > root.val && q.val > root.val) {
            return checkTreeNode(root.right, p,q);
        }

        else return root;
    }
}
