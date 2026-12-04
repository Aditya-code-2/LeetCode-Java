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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode CurrentNode = head;

        while(CurrentNode != null && CurrentNode.next != null){
            if(CurrentNode.val == CurrentNode.next.val){
                CurrentNode.next = CurrentNode.next.next;
            }else{
                CurrentNode = CurrentNode.next;
            }
        }
        return head;
       
        
    }
}