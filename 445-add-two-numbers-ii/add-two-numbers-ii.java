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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();

        ListNode temp1 = l1 ;
        ListNode temp2 = l2 ;
        while(temp1 != null){
            s1.push(temp1.val);
            temp1 = temp1.next ;
        }
        System.out.println(s1);

        while(temp2 != null){
            s2.push(temp2.val);
            temp2 = temp2.next ;
        }
        System.out.println(s2);

        int carry = 0 ;
        int sum = 0 ;
        ListNode next = null;
        while( !s1.isEmpty() && !s2.isEmpty() ){
            int sum1 = s1.pop();
            int sum2 = s2.pop();
            System.out.println(sum1+" "+sum2);
            sum = sum1+sum2+carry;
            System.out.println(sum);
            ListNode newnode = new ListNode(sum%10,next);
            carry = sum/10 ;
            System.out.println(carry);
            next = newnode ;
            
        }

        while(!s1.isEmpty()){
            int ls1 = s1.pop()+carry;
            ListNode newnode = new ListNode(ls1%10,next);
            next = newnode ;
            carry = ls1/10 ;
        }

        while(!s2.isEmpty()){
            int ls2 = s2.pop()+carry ;
            ListNode newnode = new ListNode(ls2%10,next);
            next = newnode;
            carry = ls2/10 ;
        }

        if(carry!=0){
            ListNode last = new ListNode(carry,next);
            next = last;
        }

        return next;
    }
}