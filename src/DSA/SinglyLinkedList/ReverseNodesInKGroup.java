package SinglyLinkedList;

public class ReverseNodesInKGroup {
    public static void main(String[] args) {
        System.out.println("1->2->3->4->5 And K=2");
        System.out.println("2->1->4->3->5");
        System.out.println("LEET CODE QUESTION == 25");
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
        /**class Solution {
            public ListNode reverse(ListNode head, ListNode groupNext){
                ListNode prev = groupNext;
                ListNode curr = head;
                while(curr != groupNext){
                    ListNode temp = curr.next;
                    curr.next = prev;
                    prev = curr;
                    curr = temp;
                }
                return prev;
            }
            public ListNode reverseKGroup(ListNode head, int k) {
                ListNode result = new ListNode(0);
                result.next = head;
                ListNode groupPrev = result;
                while(true){
                    ListNode kth = groupPrev;
                    int count = 0;
                    while(kth.next != null && count < k){
                        kth = kth.next;
                        count++;
                    }
                    if(count < k) break;

                    ListNode groupNext = kth.next;
                    ListNode groupStart = groupPrev.next;
                    ListNode newHead = reverse(groupStart, groupNext);
                    groupPrev.next = newHead;
                    groupPrev = groupStart;
                }
                return result.next;
            }
        } **/
    }
}
