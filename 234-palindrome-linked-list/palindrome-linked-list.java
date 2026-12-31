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
        ListNode temp = head ;
        Stack<Integer> s = new Stack<>();

        while(temp!=null){
            s.push(temp.val);
            temp = temp.next;
        }

        ListNode res = head ;
        while(!s.isEmpty()){
            if(s.pop() != res.val){
                return false;
            }
            res = res.next ;
        }

        return true;
    }
}