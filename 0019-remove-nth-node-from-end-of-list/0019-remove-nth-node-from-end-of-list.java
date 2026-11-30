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

        if(head == null || head.next == null) {
            return null;
        }

        int i;
        ListNode fast = head;

        for(i = 0; i < n; i++) {
            fast = fast.next;
        }

        // Important change
        if(fast == null) {
            return head.next;
        }

        ListNode slow = head;

        while(fast != null && fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;

        return head;
    }
}
