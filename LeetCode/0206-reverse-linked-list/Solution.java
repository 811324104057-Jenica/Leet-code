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
    public ListNode reverseList(ListNode head) {
        if(head==null){
            return head;
        }
        ListNode newHead=null;
        ListNode temp=head;
        while(temp!=null){
            ListNode t=temp.next;
            temp.next=newHead;
            newHead=temp;
            temp=t;
        }
        return newHead;
    }
}