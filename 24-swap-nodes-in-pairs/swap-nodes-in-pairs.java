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
    public ListNode swapPairs(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode temp=dummy;
        ListNode temp1=dummy.next;
        ListNode temp2=dummy.next.next;
        while(temp.next != null && temp.next.next != null){
            temp.next=temp2;
            temp1.next=temp2.next;
            temp2.next=temp1;

            temp = temp1;
            temp1 = temp.next;
            if(temp1 == null) break;

            temp2 = temp1.next;
            if(temp2 == null) break;

        }
        return dummy.next;
    }
}