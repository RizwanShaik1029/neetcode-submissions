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
        ListNode dummy = new ListNode(0,head);
        ListNode groupPrev = dummy;
        while(true)
        {
            ListNode kthNode = kthNode(groupPrev,k);
            if(kthNode == null)
            {
                break;
            }
            ListNode groupNext = kthNode.next;
            ListNode prev = groupNext;
            ListNode cur = groupPrev.next;
            while(cur != groupNext)
            {
                ListNode next = cur.next;
                cur.next = prev;
                prev = cur;
                cur = next;
            }
            ListNode temp = groupPrev.next;
            groupPrev.next  = kthNode;
            groupPrev = temp;

        }
        return dummy.next;
    }
    public ListNode kthNode(ListNode node , int t)
    {
        while(node != null && t>0)
        {
            node = node.next;
            t--;
        }
        return node;
    }
}
/*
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
*/