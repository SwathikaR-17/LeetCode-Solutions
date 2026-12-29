/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */
class Solution {
    public void deleteNode(ListNode node) {
        //the main idea is here since we are not given a head node we simply copy the next node value into the curr node
        node.val = node.next.val;
        //then skip the next node 
        node.next = node.next.next;
    }
}