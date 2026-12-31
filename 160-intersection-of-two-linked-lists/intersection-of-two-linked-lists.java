/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int sizeA = 0 ;
        int sizeB = 0 ;

        ListNode tempA1 = headA ;
        ListNode tempB1 = headB ;

        while(tempA1!=null){
            sizeA++;
            tempA1=tempA1.next;
        }
        while(tempB1!=null){
            sizeB++;
            tempB1=tempB1.next;
        }

        ListNode left = headA ;
        ListNode right = headB ;

        int diff = sizeA-sizeB ;
        if( diff > 0){
            while(diff!=0){
                left = left.next ;
                diff--;
            }
        }
        else if( diff < 0 ){
            while(diff!=0){
                right = right.next ;
                diff++;
            }
        }

        while(left!=null){
            if(left==right){
                return left;
            }
            left = left.next ;
            right = right.next ;
        }

        return null ;
    }
}