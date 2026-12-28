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
    HashMap<Integer,Integer> map=new HashMap<>();
    public void help(TreeNode root){
        if(root==null){
            return ;
        }
        map.put(root.val,map.getOrDefault(root.val,0)+1);
        help(root.left);
        help(root.right);
    }
    public int[] findMode(TreeNode root) {
        help(root);
        int max=0;
        for(int key:map.keySet()){
            if(map.get(key)>max){
                max=map.get(key);
            }
        }
        int count=0;
        for(int key:map.keySet()){
            if(map.get(key)==max){
                count++;
            }
        }
        int[] arr=new int[count];
        int i=0;
        for(int key:map.keySet()){
            if(map.get(key)==max){
                arr[i]=key;
                i++;
            }
        }
        return arr;
    }
}