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
    public void reorderList(ListNode head) {
        ListNode root = head;
        ListNode tail = root;

        List<ListNode> lst = new ArrayList<>();

        while (tail != null) {
            lst.add(tail);
            tail = tail.next;
        }
        List<ListNode> lst1 = new ArrayList<>();
        int l = 0, r = lst.size() - 1;
        while (l <= r) {
            if (l == r && (lst.size() % 2 != 0)) {
                lst1.add(lst.get(l));
                l++;
            } else {
                lst1.add(lst.get(l));
                lst1.add(lst.get(r));
                l++;
                r--;
            }
        }
        for (int i = 1; i < lst1.size(); i++) {
            root.next = lst1.get(i);
            root = root.next;
            root.next = null;
        }
    }
}
