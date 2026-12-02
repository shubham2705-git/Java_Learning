package SinglyLinkedList;

public class SwapAdjacentNode {
    public static void main(String[] args) {
        System.out.println("Swap Adjacent Nodes");
        System.out.println("1->2->3->4");
        System.out.println("2->1->4->3");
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
        /** class Solution {
            public ListNode swapPairs(ListNode head) {
                ListNode result = new ListNode(0);
                result.next = head;
                ListNode temp = result;
                ListNode first = head;
                while(first != null && first.next != null){
                    ListNode second = first.next;
                    first.next = second.next;
                    second.next = first;
                    temp.next = second;

                    temp = first;
                    first = temp.next;
                }
                return result.next;
            }
        } **/
    }
}
