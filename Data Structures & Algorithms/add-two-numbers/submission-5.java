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
        ListNode temp = new ListNode();
        ListNode sum = temp;
        boolean carry = false;
        while (l1 != null || l2 != null) {
            int tempSum = carry ? 1 : 0;
            carry = false;
            if (l1 != null) {
                tempSum += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                tempSum += l2.val;
                l2 = l2.next;
            }
            carry = tempSum >= 10;
            temp.next = new ListNode(tempSum % 10);
            temp = temp.next;
        }
        if (carry) {
            temp.next = new ListNode(1);
            temp = temp.next;
        }
        return sum.next;
    }
}
