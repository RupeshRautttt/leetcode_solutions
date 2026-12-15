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
    public void reorderList(ListNode head) {
        ListNode fast=head;
        ListNode slow=head;
        // find mid elem
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;

        }
        // divide the list into 2 parts
        ListNode second=slow.next;
        slow.next=null;

        // reverse second list
        ListNode prev=null;
        ListNode curr=second;
        while(curr!=null){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

        // merge both lists

        ListNode first=head;
         second=prev;
        while(second!=null){
            ListNode next1=first.next;
            ListNode next2=second.next;
            first.next=second;
            second.next=next1;
            first=next1;
            second=next2;
        }
    }
}