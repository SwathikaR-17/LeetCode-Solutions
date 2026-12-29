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
    public ListNode reverseKGroup(ListNode head, int k) {
        //dummy node cration
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        //groupPrev tracks the node bfr the current group
        ListNode groupPrev = dummy;
        while(true) {
            //goal is to find the kthNode to reverse it easily
            ListNode kthNode = groupPrev;
            int i=0;
            //i variable is maintained to track the kth node
            while(i<k && kthNode!=null) {
                kthNode = kthNode.next;
                i++;
            }
            //if the kthnode is null or less than the k value, break it 
            if(kthNode==null) {
                break;
            }
            //groupstart is the start node of the current group
            //groupnext is the start node of the next group
            ListNode groupStart = groupPrev.next;
            ListNode groupNext = kthNode.next;
            //prev is given to the groupnext so that it connected again
            ListNode prev = groupNext;
            ListNode curr = groupStart;
            //this loop makes sure that every node in that group is reversed 
            for(int j=0;j<k;j++) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            //used for reconnecting 
            groupPrev.next = prev;
            //moves the groupprev pointer thats it
            groupPrev = groupStart;
        }
        return dummy.next;
    }
}