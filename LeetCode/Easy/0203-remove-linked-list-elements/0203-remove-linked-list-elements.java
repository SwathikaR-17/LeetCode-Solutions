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
    public ListNode removeElements(ListNode head, int val) {
        ListNode temp = head;
        //when itself is the value then we increment the head directly
        while(head!=null && head.val==val) {
            head = head.next;
        }
        //used to search temp.next variable first and temp!=null makes sure it doesnt hit the null error at the end of traversal
        while(temp!=null && temp.next!=null) {
            if(temp.next.val==val) {
                temp.next = temp.next.next;
            } else 
                temp = temp.next;
        }
        return head;
    }
}