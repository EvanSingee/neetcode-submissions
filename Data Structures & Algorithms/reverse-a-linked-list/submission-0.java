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
    public ListNode reverseList(ListNode head) {
        ListNode nxt = new ListNode();
        ListNode cur = new ListNode();
        ListNode prev = new ListNode();
        cur = head;
        if (head == null) return null;
        nxt = cur.next;
        cur.next = null;
        while(nxt!=null){
            prev = cur;
            cur = nxt;
            nxt = nxt.next;
            cur.next = prev;
        }
        return cur;
    }
}