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
    public ListNode rotateRight(ListNode head, int k) {
        int i;
        if(head==null || head.next==null || k==0){
            return head;
        }
        int len=1;
        ListNode  temp=head;
        while(temp.next!=null){
            len++;
            temp=temp.next;
        }
       
        
        ListNode newLast=head;
        k=k%len;
        if(k==0){
            return head;
        }
        int m=len-k;
        temp.next=head;

        for(i=1;i<m;i++){
             
            newLast=newLast.next;
           
        }
        ListNode newhead=newLast.next;
        newLast.next=null;
        return newhead;
    }
}