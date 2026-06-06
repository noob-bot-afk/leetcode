package com.java.leetcode.linkedlist;

import com.java.leetcode.Utils;

import java.util.HashMap;
import java.util.Map;

public class RemoveDuplicatesfromSortedListII {
    public static void main(String[] args) {
        ListNode testNode = new ListNode(1, new ListNode(1, new ListNode(1, new ListNode(2, new ListNode(3)))));
        ListNode testNode1 = new ListNode(1, new ListNode(2, new ListNode(2)));
        ListNode.printListNode(testNode);
        ListNode.printListNode(deleteDuplicates(testNode));
    }

    public static ListNode deleteDuplicates0(ListNode head) {
        Map<Integer, Integer> count = new HashMap<>();

        ListNode current = head;
        ListNode prev = null;
        ListNode res = null;

        while (current != null) {
            count.put(current.val, count.getOrDefault(current.val, 0) + 1);
            current = current.next;
        }

        current = head;

        while (current != null) {
            if (count.get(current.val) == 1) {
                if (prev != null) {
                    prev.next = new ListNode(current.val);
                    prev = prev.next;
                } else {
                    prev = new ListNode(current.val);

                    res = prev;
                }

            }
            current = current.next;
        }
        return res;
    }


    public static ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head; // pointer head to scan through the list
        ListNode prev = dummy;    // a pointer that tracks the last confirmed unique node

        while (head != null) {
            // Detect duplicate sequence
            if (head.next != null && head.val == head.next.val) {
                // Skip all nodes with same value
                while (head.next != null && head.val == head.next.val) {
                    head = head.next;
                }
                // Remove duplicates entirely
                prev.next = head.next;
            } else {
                prev = prev.next; // move to the next distinct value
            }
            head = head.next;
        }
        return dummy.next;
    }

}

