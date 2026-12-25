/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {

        Map<Node,Node> map = new HashMap<>();
        Node ans = new Node(-1);
        Node dummy = ans;
        Node tail = head;
        while(tail != null)
        {
            dummy.next = new Node(tail.val);
            map.put(tail,dummy.next);
            dummy = dummy.next;
            tail = tail.next;
        }
        tail = head;
        dummy = ans.next;
        while(tail != null)
        {
            dummy.random = map.get(tail.random);
            dummy = dummy.next;
            tail = tail.next;
        }
        return ans.next;






        /*
        Node tail = head;
        Node ans = new Node(-1);
        Node dummy = ans;
        HashMap<Node,Node> map = new HashMap<>();
        while (tail != null) {
            int val = tail.val;
            dummy.next = new Node(val);
            map.put(tail,dummy.next);
            tail = tail.next;
            dummy = dummy.next;
        }
        tail = head;
        dummy = ans.next;
        while(dummy != null)
        {
            dummy.random = map.get(tail.random);
            dummy = dummy.next;
            tail = tail.next;
        }
        
        
        return ans.next;
        */
    }
}
