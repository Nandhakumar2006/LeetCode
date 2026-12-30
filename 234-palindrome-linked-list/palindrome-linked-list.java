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

        while(fast.next != null && fast.next.next != null){
            fast = fast.next.next ;
            slow = slow.next ;
        }

        if(fast.next != null){
            slow = slow.next ;
        }

        ListNode next = null;
        while(slow!=null){
            ListNode newnode = new ListNode(slow.val,next);
            next = newnode ;
            slow = slow.next ;

        }

        
        ListNode temp1 = next ;
        while(temp1!=null){
            System.out.println(temp1.val);
            temp1 = temp1.next;
        }

        ListNode temp = head ;

        while( next!=null){
            if(next.val != temp.val ){
                return false;
            }

            temp = temp.next;
            next = next.next;
        }

        return true;
    }
}