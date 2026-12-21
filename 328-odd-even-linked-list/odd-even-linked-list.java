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
    public ListNode oddEvenList(ListNode head) {
        if(head==null||head.next==null) return head;
        List<Integer> oddEven = new ArrayList<>();
        ListNode temp1 = head;
        ListNode temp2 = head.next ;
        while(temp1!= null && temp1.next!=null){
            oddEven.add(temp1.val);
            temp1=temp1.next.next;
        }
        if(temp1!=null){
            oddEven.add(temp1.val);
        }
        while(temp2!= null && temp2.next!=null){
            oddEven.add(temp2.val);
            temp2=temp2.next.next;
        }
        if(temp2!=null){
            oddEven.add(temp2.val);
        }
        ListNode ans = head ;
        for(int i = 0 ; i < oddEven.size() ; i++){
            ans.val = oddEven.get(i);
            ans = ans.next ;
        }

        return head ;
    }
}