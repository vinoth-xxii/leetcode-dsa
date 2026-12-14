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

    public void swapValues(ListNode leftNode, ListNode rightNode){
        int temp = leftNode.val;
        leftNode.val = rightNode.val;
        rightNode.val = temp;
    }

    public ListNode swapNodes(ListNode head, int k) {
        ListNode left = head;
        ListNode right = head;

        ListNode foundLeft = null;

        while(k > 1){
            left = left.next;
            k--;
        }

        foundLeft = left;

        while(left.next != null){
            right = right.next;
            left = left.next;
        }

        swapValues(foundLeft, right);
        return head;
    }
}