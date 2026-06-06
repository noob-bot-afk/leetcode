package com.java.leetcode.linkedlist;

import java.util.HashSet;

public class RemoveDuplicatesfromUnsortedList {

    // 1->2->3->4->3->1
    public static void main(String[] args) {
        ListNode node = new ListNode(1,new ListNode(4,new ListNode(3,new ListNode(4,new ListNode(3, new ListNode(1))))));
        ListNode.printListNode(deleteDuplicates(node));
    }

    public static ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        HashSet<Integer> set = new HashSet<>();

        while (head != null) {

            if (set.contains(head.val)) {
                // Remove current node
                prev.next = head.next;
            } else {
                // Keep current node
                set.add(head.val);
                prev = prev.next;
            }
            head = head.next;
        }

        return dummy.next;
    }
}
