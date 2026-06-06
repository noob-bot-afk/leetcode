package com.java.leetcode.linkedlist;

import java.util.HashMap;
import java.util.Map;

public class RemoveDuplicatesfromUnsortedListII {
    // 1->2->3->4->3->1
    public static void main(String[] args) {
        ListNode node = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(3, new ListNode(1))))));
        ListNode.printListNode(deleteDuplicates(node));
    }

    public static ListNode deleteDuplicates(ListNode head) {
        // Count frequencies
        Map<Integer, Integer> freq = new HashMap<>();
        ListNode curr = head;
        while (curr != null) {
            freq.put(curr.val, freq.getOrDefault(curr.val, 0) + 1);
            curr = curr.next;
        }

        // Remove duplicates
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        curr = head;

        while (curr != null) {
            if (freq.get(curr.val) > 1) {
                // remove current node
                prev.next = curr.next;
            } else {
                // keeep current node
                prev = prev.next;
            }
            curr = curr.next;
        }

        return dummy.next;
    }
}
