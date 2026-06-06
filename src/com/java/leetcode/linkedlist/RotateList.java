package com.java.leetcode.linkedlist;

public class RotateList {

        public ListNode rotateRight(ListNode head, int k) {
            if (head == null || head.next == null || k == 0) {
                return head;
            }

            // Find length and tail
            int n = 1;
            ListNode tail = head;

            while (tail.next != null) {
                tail = tail.next;
                n++;
            }

            // Effective rotations
            k %= n;
            if (k == 0) {
                return head;
            }

            // Make circular list
            tail.next = head;

            // Find new tail
            int steps = n - k - 1;
            ListNode newTail = head;

            for (int i = 0; i < steps; i++) {
                newTail = newTail.next;
            }

            // Break circle
            ListNode newHead = newTail.next;
            newTail.next = null;

            return newHead;
        }


    public ListNode rotateRight2(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // Find length
        int n = 0;
        ListNode curr = head;

        while (curr != null) {
            n++;
            curr = curr.next;
        }

        k %= n;
        if (k == 0) {
            return head;
        }

        ListNode fast = head;
        ListNode slow = head;

        // Move fast k steps ahead
        for (int i = 0; i < k; i++) {
            fast = fast.next;
        }

        // Move both until fast reaches tail
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        ListNode newHead = slow.next;

        slow.next = null;   // break
        fast.next = head;   // reconnect tail to old head

        return newHead;
    }

}
