package com.java.leetcode.linkedlist;

public class ReverseNodesinKGroup {
    public static void main(String[] args) {
        ListNode node = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        ListNode.printListNode(reverseKGroup(node, 3));
    }

    // Iterative solution
    public static ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode groupPrev = dummy;

        while (true) {
            ListNode kthNode = getKthNode(groupPrev, k);

            if (kthNode == null) break;

            ListNode groupNext = kthNode.next;

            // Reverse group
            ListNode curr = groupPrev.next;
            ListNode prev = groupNext;

            while (curr != groupNext) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            // Reconnect
            ListNode temp = groupPrev.next; // old head, current tail
            groupPrev.next = kthNode;
            groupPrev = temp;
        }

        return dummy.next;
    }


    private static ListNode getKthNode(ListNode node, int k) {
        while (node != null && k > 0) {
            node = node.next;
            k--;
        }
        return node;
    }

    // Recursive solution
    public static ListNode reverseKGroup2(ListNode head, int k) {

        ListNode node = head;
        // Check if there are at least k nodes
        for (int i = 0; i < k; i++) {
            if (node == null) return head;
            node = node.next;
        }

        // Reverse first k nodes
        ListNode prev = null;
        ListNode curr = head;

        for (int i = 0; i < k; i++) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // Reconnect the list, head is now the tail of the reversed group
        head.next = reverseKGroup2(curr, k);
        // prev is the new head of the reversed group
        return prev;
    }

    public static ListNode reverseKGroup0(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode curr = head;
        int length = 0;

        while (curr != null) {
            curr = curr.next;
            length++;
        }

        curr = head;


        ListNode prevGroupTail = dummy;
        int index = 0;

        while (curr != null) {
            if (length - index * k >= k) {
                ListNode groupHead = null;
                ListNode groupTail = null;
                for (int i = 0; i < k; i++) {
                    if (i == 0) groupHead = curr;
                    if (i == k - 1) groupTail = curr;
                    curr = curr.next;
                }
                groupTail.next = null;
                ListNode newGroupHead = reverse(groupHead);
                prevGroupTail.next = newGroupHead;
                prevGroupTail = groupHead;

            } else {
                prevGroupTail.next = curr;
                break;
            }

            index++;
        }

        return dummy.next;
    }

    private static ListNode reverse(ListNode node) {
        ListNode prev = null;
        ListNode curr = node;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

}






