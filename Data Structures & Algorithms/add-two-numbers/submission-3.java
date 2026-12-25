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
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int sum =carry;
            if(l1 != null)
            {
                sum = sum + l1.val;
                l1 = l1.next;
            }
            if(l2 != null)
            {
                sum = sum +l2.val;
                l2 = l2.next;
            }
            carry = sum/10;
            cur.next = new ListNode(sum %10);
            cur = cur.next;
        }
        return dummy.next;

        /*
        ListNode ans = new ListNode(-1);
        ListNode sol = ans;
        int k = 0;
        while (l1 != null && l2 != null) {
            int sum = l1.val + l2.val;
            if (sum > 9 && k == 0) {
                sum = sum - 10;
                k = 1;
            } else if (sum >= 9 && k == 1) {
                sum = (sum + 1) - 10;
                k = 1;
            } else if (sum < 9 && k == 1) {
                sum = sum + 1;
                k = 0;
            } else {
                sum = sum;
            }
            sol.next = new ListNode(sum);
            sol = sol.next;
            l1 = l1.next;
            l2 = l2.next;
        }
        while (l1 != null) {
            if (k == 1) {
                if ((l1.val + 1) > 9) {
                    k = 1;
                    sol.next = new ListNode(0);
                } else {
                    sol.next = new ListNode(1 + l1.val);
                    k = 0;
                }
            } else {
                sol.next = new ListNode(l1.val);
            }
            l1 = l1.next;
            sol = sol.next;
        }
        while (l2 != null) {
            if (k == 1) {
                if ((l2.val + 1) > 9) {
                    k = 1;
                    sol.next = new ListNode(0);
                } else {
                    sol.next = new ListNode(1 + l2.val);
                    k = 0;
                }
            } else {
                sol.next = new ListNode(l2.val);
            }
            l2 = l2.next;
            sol = sol.next;
        }
        if (k == 1) {
            sol.next = new ListNode(1);
        }
        return ans.next;
        */
    }
}
