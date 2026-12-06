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
    public boolean hasCycle(ListNode head) {
        ListNode fast =head;
        ListNode slow =head;
        // ListNode cur = head;
        while(fast != null && fast.next != null)
        {
            fast = fast.next.next;
            slow = slow.next;
            if(slow == fast)
            {
                return true;
            }
        }
        return false;
        /*
        ListNode pre = head;
        ListNode cur = head;
        int slow =1,fast=1;
        while (cur != null) {
           while(slow < fast)
           {
                if(pre != cur)
                {
                    pre = pre.next;
                    slow++;
                }
                else{
                    return true;
                }
           }
            cur = cur.next;
            fast++;
            slow =1;
            pre = head;
        }
        return false;
        */
        /*
        Set<ListNode> set = new HashSet<>();
        while(head != null)
        {
            if(!set.contains(head))
            {
                set.add(head);
            }
            else{
                return true;
            }
            head = head.next;
        }
        return false;
        */

    }
}
