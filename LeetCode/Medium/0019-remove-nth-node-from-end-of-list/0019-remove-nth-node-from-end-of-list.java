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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dum = new ListNode(0, head);
        ListNode fast = dum;
        ListNode slow = dum;
        //so this method is called as n-gap two pointers which contains fast and slow 
        //here the gap is maintained between fast and slow using for loop and the i value starts with dummy one so dont get confused
        for(int i=0;i<=n;i++) {
            fast = fast.next;
        }
        //slow and fast pointers are moved until the end 
        while(fast!=null) {
            slow = slow.next;
            fast = fast.next;
        }
        //here that node is skipped
        slow.next = slow.next.next;
        return dum.next;  
    }
}