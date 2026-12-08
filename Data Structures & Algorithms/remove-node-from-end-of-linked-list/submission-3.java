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
        List<ListNode> lst = new ArrayList<>();
        ListNode cur  = head;
        ListNode tail = new ListNode(0);
        ListNode ans = tail;
        int len =0;
        while(cur != null) {
            cur = cur.next;
            len++;
        }
        if(len ==1)
        {
            return null;
        }
        else if(len ==2)
        {
            if(n==1)
            {
                head.next = null;
                return head;
            }
            else{
                return head.next;
            }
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
    }
}
