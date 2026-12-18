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
    public ListNode merge2List(ListNode l1, ListNode l2){
        ListNode dummy = new ListNode();
        ListNode ans = dummy;

        if(l1 == null && l2 == null){
            return dummy.next;
        }
        if(l1 == null){
            return l2;
        }
        if(l2 == null){
            return l1;
        }
        while(l1 != null && l2 != null){
            if(l1.val < l2.val){
                ans.next = new ListNode(l1.val);
                l1 = l1.next;
            }
            else{
                ans.next = new ListNode(l2.val);
                l2 = l2.next;
            }
            ans = ans.next;
        }

        while(l1 != null){
            ans.next = new ListNode(l1.val);
            ans = ans.next;
            l1 = l1.next;
        }
         while(l2 != null){
            ans.next = new ListNode(l2.val);
            ans = ans.next;
            l2 = l2.next;
        }

        return dummy.next;
    }
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode result = null;
        for(int i = 0; i < lists.length; i++){
            result = merge2List(result,lists[i]);
        }
        return result;
    }
}