package com.java.leetcode.sorting;

import com.java.leetcode.linkedlist.ListNode;

public class InsertionSortList {

    public static void main(String[] args) {
        ListNode node = new ListNode(4, new ListNode(2, new ListNode(3, new ListNode(1))));
        ListNode.printListNode(insertionSortList(node));

    }

    // Time: O(n^2) in the worst case (same as standard insertion sort).
    // Space: O(1) extra space.
    public static ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode(0); // start of the sorted list
        ListNode curr = head;

        while (curr != null) {

            // Find insertion position
            ListNode prev = dummy;
            while (prev.next != null && curr.val > prev.next.val) {
                prev = prev.next;
            }

            // Insert curr between prev and prev.next
            ListNode next = curr.next;
            curr.next = prev.next;
            prev.next = curr;
            curr = next;
        }

        return dummy.next;
    }

}
