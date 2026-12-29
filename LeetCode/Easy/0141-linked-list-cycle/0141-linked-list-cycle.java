/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        //we check for fast because what if the first one is only null like in 4th test case
        while(fast!=null && fast.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
            //compare the actual nodes rather than values
            if(fast==slow) 
                return true;
        }
        return false;
    }
}