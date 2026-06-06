package com.java.leetcode.linkedlist;

public class PartitionList {
    public static void main(String[] args) {
        ListNode node = new ListNode(1,new ListNode(4, new ListNode(3, new ListNode(2, new ListNode(5, new ListNode(2))))));
        ListNode.printListNode(partition(node, 3));
    }

    public static ListNode partition(ListNode head, int x) {
        ListNode smallDummy = new ListNode(0);
        ListNode largeDummy = new ListNode(0);

        ListNode small = smallDummy;
        ListNode large = largeDummy;

        while (head != null) {
            if (head.val < x) {
                small.next = head;
                small = small.next;
            } else {
                large.next = head;
                large = large.next;
            }
            head = head.next;
        }

        large.next = null;          // important
        small.next = largeDummy.next;

        return smallDummy.next;
    }
}
