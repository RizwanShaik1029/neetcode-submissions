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
        ListNode dummy = new ListNode(0,head);
        ListNode left = dummy;
        ListNode right = head;
        while(n>0)
        {
            right = right.next;
            n--;
        }
        while(right != null)
        {
            left = left.next;
            right = right.next;
        }
        left.next = left.next.next;
        return dummy.next;
        /*
        ListNode cur  = head;
        ListNode tail = new ListNode(0);
        ListNode ans = tail;
        int len =0;
        while(cur != null) {
            cur = cur.next;
            len++;
        }
        int m = len - n + 1, count = 1;
        while(head != null)
        {
            if(count == m)
            {
                ans.next = head.next;
                break;
            }
            ans.next = head;
            ans = ans.next;
            head = head.next;
            count++;
        }
        return tail.next;
        */
    }
}
