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
        if(lists == null || lists.length==0)
        {
            return null;
        }
        return divide(lists,0,lists.length-1);
    }
    public ListNode divide(ListNode[] lists, int left, int right)
    {
        if(left == right)
        {
            return lists[left];
        }
        int mid = (left+right)/2;
        ListNode leftList = divide(lists,left,mid);
        ListNode rightList = divide(lists,mid+1,right);
        return conqure(leftList,rightList);
    }
    public ListNode conqure(ListNode leftList, ListNode rightList)
    {
        ListNode dummy = new ListNode(-1);
        ListNode carry = dummy;
        while(leftList != null && rightList != null)
        {
            if(leftList.val <= rightList.val)
            {
                carry.next = new ListNode(leftList.val);
                leftList = leftList.next;
            }
            else{
                carry.next = new ListNode(rightList.val);
                rightList = rightList.next;
            }
            carry = carry.next;
        }
        while(leftList != null)
        {
            carry.next = new ListNode(leftList.val);
            carry = carry.next;
            leftList = leftList.next;
        }
        while(rightList != null)
        {
            carry.next = new ListNode(rightList.val);
            carry = carry.next;
            rightList = rightList.next;
        }
        return dummy.next;
        
    }
}
