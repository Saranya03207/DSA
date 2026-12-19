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
    public void preOrder(TreeNode root,LinkedList<Integer> ans){
        if(root == null){
            return;
        }
         ans.add(root.val);
         preOrder(root.left,ans);
         preOrder(root.right,ans);
    }
    public void flatten(TreeNode root) {
        if(root == null){
            return;
        }
        LinkedList<Integer> ans = new LinkedList<>();
        preOrder(root,ans);
        
        TreeNode res = root;

        for(int edupudi = 1; edupudi < ans.size(); edupudi++){
            res.left = null;
            res.right = new TreeNode(ans.get(edupudi));

            res = res.right;
        }
        res.left = null;
        res.right = null;
    }
}