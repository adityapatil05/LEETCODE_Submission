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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> inorder=new ArrayList<>();
        inorder(root,inorder);
        return inorder;
    }
    private void inorder(TreeNode node, List<Integer> inorder){
        if(node==null) return;
        if(node!=null){
            inorder(node.left,inorder);
            inorder.add(node.val);
            inorder(node.right,inorder);
        }
    }
}

