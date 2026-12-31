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
    public boolean isPalindrome(ListNode head) {
        ListNode fast = head ;
        ListNode slow = head ;

        while(fast!=null && fast.next!=null){
            slow = slow.next ;
            fast = fast.next.next ;
        }

        ListNode pre = null ;

        while(slow!=null){
            ListNode nextnode = slow.next ;
            slow.next = pre ;
            pre = slow ;
            slow = nextnode; 
        }

        ListNode temp = head ;
        while(pre!=null){
            if(pre.val!=temp.val){
                return false;
            }
            temp = temp.next;
            pre = pre.next;
        }

        return true;
    }
}