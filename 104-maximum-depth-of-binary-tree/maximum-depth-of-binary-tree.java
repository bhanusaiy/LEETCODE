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
    public int maxDepth(TreeNode root) {
        if(root==null){
            return 0;
        }
        int leftdepth=0;
        int rightdepth=0;
        if(root.left!=null){
            
            leftdepth=maxDepth(root.left);
        }
        if(root.right!=null){
            
           
           rightdepth= maxDepth(root.right);
        }
        if(leftdepth>rightdepth){
            return leftdepth+1;
        }else if(leftdepth==rightdepth){
        return leftdepth+1;
        }
        else{
            return rightdepth+1;
        }
    }
}