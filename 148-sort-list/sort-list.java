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
    public ListNode sortList(ListNode head) {
        ArrayList<Integer> arr = new ArrayList<>();
        ListNode c1 = head;
        
        
   while (c1 != null) {
            arr.add(c1.val);
            c1 = c1.next;
        }

        Collections.sort(arr);
        c1 = head;
        int k= 0;
        while(c1!=null){
            c1.val  = arr.get(k++);
            c1 = c1.next;
        }
        return head;
    }
}