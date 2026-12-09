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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode head = new ListNode(-1);
        ListNode tail = head;
        /*
                while(list1 != null && list2 != null)
                {
                    if(list1.val <= list2.val)
                    {
                        tail.next = list1;
                        tail = tail.next;
                        list1 = list1.next;
                    }
                    else{
                        tail.next = list2;
                        tail = tail.next;
                        list2 = list2.next;
                    }
                }
                while(list1 != null)
                {
                    tail.next = list1;
                    tail = tail.next;
                    list1 = list1.next;
                }
                while(list2 != null)
                {
                    tail.next = list2;
                    tail = tail.next;
                    list2 = list2.next;
                }
                return head.next;

        */
        /*
        List<Integer> lst = new ArrayList<>();
        while(list1 != null)
        {
            lst.add(list1.val);
            list1 = list1.next;
        }
        while(list2 != null)
        {
            lst.add(list2.val);
            list2 = list2.next;
        }
        Collections.sort(lst);
        ListNode res = new ListNode(-1);
        ListNode dummy = res;
        for(int i=0;i<lst.size();i++)
        {
            dummy.next = new ListNode(lst.get(i));
            dummy = dummy.next;
        }
        return res.next;
        */

        List<ListNode> lst = new ArrayList<>();
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                ListNode next = list1.next;
                list1.next = null;
                lst.add(list1);
                list1 = next;
            } else {
                ListNode next = list2.next;
                list2.next = null;
                lst.add(list2);
                list2 = next;
            }
        }
        while (list1 != null) {
            ListNode next = list1.next;
            list1.next = null;
            lst.add(list1);
            list1 = next;
        }
        while (list2 != null) {
            ListNode next = list2.next;
            list2.next = null;
            lst.add(list2);
            list2 = next;
        }
        for(int i=0;i<lst.size();i++)
        {
            tail.next = lst.get(i);
            tail = tail.next;
        }
        return head.next;
    }
}