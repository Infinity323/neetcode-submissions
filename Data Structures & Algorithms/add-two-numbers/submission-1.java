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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode();
        ListNode newCurrent = dummy;
        boolean carry = false;
        while (l1 != null || l2 != null) {
            int l1Val = l1 != null ? l1.val : 0;
            int l2Val = l2 != null ? l2.val : 0;
            int newVal = l1Val + l2Val;
            if (carry) {
                newVal++;
                carry = false;
            }
            if (newVal >= 10) {
                newVal %= 10;
                carry = true;
            }
            newCurrent.next = new ListNode(newVal);
            newCurrent = newCurrent.next;
            System.out.println(newCurrent.val);
            if (l1 != null) {
                l1 = l1.next;
            }
            if (l2 != null) {
                l2 = l2.next;
            }
        }
        if (carry) {
            newCurrent.next = new ListNode(1);
        }
        return dummy.next;
    }
}
