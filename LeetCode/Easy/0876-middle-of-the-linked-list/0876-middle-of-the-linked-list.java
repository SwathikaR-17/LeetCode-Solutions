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
    public ListNode middleNode(ListNode head) {
        //fast and slow pointers
        ListNode slow = head;
        ListNode fast = head;
        ListNode temp = head;
        int c=0;
        //fast reaches the end first so slow stops exactly at middle
        while(fast.next!=null && fast.next.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        //sec element when there are two 
        if(fast.next!=null)
            return slow.next;
        else
            return slow;
    }
}