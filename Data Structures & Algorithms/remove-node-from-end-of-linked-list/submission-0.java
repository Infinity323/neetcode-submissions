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
        ListNode dummy = new ListNode(0, head);
        ListNode temp = head;
        for (int i = 0; i < n; i++) {
            temp = temp.next;
        }
        ListNode nodeBeforeNth = dummy;
        while (temp != null) {
            nodeBeforeNth = nodeBeforeNth.next;
            temp = temp.next;
        }
        nodeBeforeNth.next = nodeBeforeNth.next.next;
        return dummy.next;
    }
}
