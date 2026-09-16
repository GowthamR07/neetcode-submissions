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
    static int count;
    public int kthSmallest(TreeNode root, int k) {
        count=0;
        return kthSmall(root,k);
    }
    private int kthSmall(TreeNode root,int k){
        if(root==null){
            return -1;
        }
        int leftResult=kthSmall(root.left,k);
        if(leftResult!=-1){
            return leftResult;
        }
        count++;
        if(count==k){
            return root.val;
        }
        int rightResult=kthSmall(root.right,k);
        if(rightResult!=-1){
            return rightResult;
        }
        return -1;
    }
}
