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
    List<Integer> list=new ArrayList<>();
    List<List<Integer>> ans=new ArrayList<>();
    public void help(TreeNode root){
        if(root==null){
            return;
        }
        list.add(root.val);
        if(root.left==null&&root.right==null){
            ans.add(new ArrayList<>(list));
        }
        help(root.left);
        help(root.right);

        //backtracking
        list.remove(list.size()-1);
    }
    public List<String> binaryTreePaths(TreeNode root) {
        help(root);
        List<String> out=new ArrayList<>();
        for(int i=0;i<ans.size();i++){
            List<Integer> list=ans.get(i);
            String ans="";
            for(int j=0;j<list.size();j++){
                ans=ans+list.get(j)+"->";
            }
            out.add(ans.substring(0,ans.length()-2));
        }
        return out;
    }
}