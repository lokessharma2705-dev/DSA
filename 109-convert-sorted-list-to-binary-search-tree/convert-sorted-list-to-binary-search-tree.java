/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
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
    public TreeNode help(ArrayList<Integer> list,int st,int end){
        if(st>end){
            return null;
        }
        int mid=(st+end+1)/2;
        TreeNode root=new TreeNode();
        root.val=list.get(mid);
        //left call
        root.left=help(list,st,mid-1);
        //right call
        root.right=help(list,mid+1,end);

        return root;
    }
    public TreeNode sortedListToBST(ListNode head) {
        ArrayList<Integer> list=new ArrayList<>();
        ListNode temp = head;
           while (temp != null) {
           list.add(temp.val);
           temp = temp.next;
            }
        return help(list,0,list.size()-1);
    }
}