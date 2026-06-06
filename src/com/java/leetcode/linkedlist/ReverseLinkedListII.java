package com.java.leetcode.linkedlist;

public class ReverseLinkedListII {

    // 1  ->  2  ->  3  ->  4   ->  5
    // head        left    right


    public static void main(String[] args) {
         ListNode node = new ListNode(1, new ListNode(2,new ListNode(3,new ListNode(4,new ListNode(5)))));
         ListNode.printListNode(reverseBetween2(node, 1,4));
    }

    public static ListNode reverseBetween1(ListNode head, int left, int right) {

        if(head == null || left == right){
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // 1. Move prev to node before left
        ListNode prev = dummy;

        for(int i = 1; i < left; i++) {
           prev = prev.next;
        }

        // 2. Identify sublist
        ListNode sublisthead = prev.next;
        ListNode current = sublisthead;

        for(int i = 1; i <= right - left; i++){
            current = current.next;
        }

        ListNode afterRight = current.next;

        // 3. Cut sublist
        current.next = null;

        // 4. Reverse sublist
        ListNode reversedListHead = reverseLinkedList(sublisthead);

        // 5. Reconnect
        prev.next = reversedListHead;
        sublisthead.next = afterRight;

        return dummy.next;
    }


    public static ListNode reverseLinkedList(ListNode head){
         ListNode prev = null;
         ListNode curr = head;

         while(curr != null) {
             ListNode next = curr.next;
             curr.next = prev;
             prev = curr;
             curr = next;
         }

         return prev;
    }

    //
    public static ListNode reverseBetween2(ListNode head, int left, int right) {
        if (head == null || left == right) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        // 1. Move prev to node before 'left'
        for(int i = 1; i < left; i++){
            prev = prev.next;
        }

        // 2. Start reversal
        ListNode curr = prev.next;

        // reverse nodes using head insertion
        for (int i = 1; i <= right - left; i++) {
            ListNode temp = curr.next;
            curr.next = temp.next;
            temp.next = prev.next;
            prev.next = temp;
        }

        return dummy.next;
    }

}
