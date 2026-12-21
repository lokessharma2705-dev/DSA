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
    public TreeNode help(int[] nums,int st,int end){
        if(st>end){
            return null;
        }
        int mid=(st+end+1)/2;
        TreeNode root=new TreeNode();
        root.val=nums[mid];
        //left call
        root.left=help(nums,st,mid-1);
        //right call
        root.right=help(nums,mid+1,end);

        return root;
    }
    public TreeNode sortedArrayToBST(int[] nums) {
        return help(nums,0,nums.length-1);
    }
}