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
    public ListNode mergeKLists(ListNode[] lists) {
        List<Integer> lst = new ArrayList<>();
        for(int i=0;i<lists.length;i++)
        {
            while(lists[i] != null)
            {
                lst.add(lists[i].val);
                lists[i]=lists[i].next;
            }
        }
        Collections.sort(lst);
        ListNode head = new ListNode(-1);
        ListNode node = head;
        for(int i=0;i<lst.size();i++)
        {
            node.next = new ListNode(lst.get(i));
            node = node.next;
        }
        return head.next;
    }
}
