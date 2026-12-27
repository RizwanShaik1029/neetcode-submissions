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
        List<Integer> lst = new ArrayList<>();
        while (head != null) {
            lst.add(head.val);
            head = head.next;
        }
        ListNode dummy = new ListNode(-1);
        ListNode cur = dummy;
        int n = lst.size()/k;
        int s= 0,m=k,count=0;
        while (n>0) {
            for (int i = k - 1; i >= s; i--) {
                cur.next = new ListNode(lst.get(i));
                cur = cur.next;
                count++;
            }
            n--;
            s=k;
            k=k+m;
        }
        if(count != lst.size())
        {
            for(int i=count;i<lst.size();i++)
            {
                cur.next = new ListNode(lst.get(i));
                cur =cur.next;
            }
        }

        return dummy.next;
    }
}
