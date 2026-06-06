package com.java.leetcode.linkedlist;

public class ReorderList {
    public static void main(String[] args) {
        ListNode node = new ListNode(1, new ListNode(2, new ListNode(3,new ListNode(4, new ListNode(5)))));
        reorderList(node);
        ListNode.printListNode(node);
    }


    public static void reorderList(ListNode head) {
        if(head == null || head.next == null) return;

        // split the list into two sublists
       ListNode fast = head;
       ListNode slow = head;

       // find the middle
       while(fast != null && fast.next != null) {
           fast = fast.next.next;
           slow = slow.next;
       }

        // Reverse the second list
        ListNode curr = slow.next;
        slow.next = null;
        ListNode prev = null;

        while (curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        ListNode nl2 = prev;
        ListNode nl1 = head;

        // Reconnect two lists
        while(nl2 != null) {
            ListNode next1 = nl1.next;
            ListNode next2 = nl2.next;
            nl1.next = nl2;
            nl2.next = next1;
            nl1 = next1;
            nl2 = next2;
        }
    }


}
