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
class Solution {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int min=Integer.MAX_VALUE,lmin=Integer.MAX_VALUE;
        List<Integer> list=new ArrayList<>();
        int ans[]=new int[2];
        int count=1;
        ListNode prev=head,temp=head.next,after=head.next.next;
        while(after!=null){
            count++;
            if((temp.val<prev.val&&temp.val<after.val)||(temp.val>prev.val&&temp.val>after.val)){
                if(list.size()>=1){
                min=count-list.get(list.size()-1);
                lmin=Math.min(min,lmin);
                }
                list.add(count);
            }
            prev=prev.next;
            after=after.next;
            temp=temp.next;
        }
        if(list.size()<2){
            ans[0]=-1;
            ans[1]=-1;
            return ans;
        }
        ans[0]=lmin;
        ans[1]=list.get(list.size()-1)-list.get(0);
        return ans;
    }
}