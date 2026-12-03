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
        ListNode baslangic = new ListNode();
        ListNode nodeSum = baslangic;
        ListNode nodeL1 = l1;
        ListNode nodeL2 = l2;
        int carry = 0;

        while (nodeL1 != null || nodeL2 != null || carry != 0) {
            int sum = carry;

            if (nodeL1 != null) {
                sum += nodeL1.val;
                nodeL1 = nodeL1.next;
            }

            if (nodeL2 != null) {
                sum += nodeL2.val;
                nodeL2 = nodeL2.next;
            }

            carry = sum / 10;
            nodeSum.next = new ListNode(sum % 10);
            nodeSum = nodeSum.next;
        }

        return baslangic.next;
    }
}
