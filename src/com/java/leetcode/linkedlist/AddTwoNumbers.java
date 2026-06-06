package com.java.leetcode.linkedlist;

import java.math.BigInteger;

public class AddTwoNumbers {
    public static void main(String[] args) {
        ListNode l1 = new ListNode(9);
        ListNode l2 = new ListNode(1,new ListNode(9,new ListNode(9,new ListNode(9,new ListNode(9,new ListNode(9, new ListNode(9, new ListNode(9,new ListNode(9,new ListNode(9))))))))));
        ListNode.printListNode(addTwoNumbers(l1, l2));
    }


    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int carry = 0;
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        while(l1 != null || l2 != null || carry != 0) {
            int num1 = l1 == null ? 0 : l1.val;
            int num2 = l2 == null ? 0 : l2.val;
            int sum = num1 + num2 + carry;
            carry = sum / 10;
            current.next = new ListNode(sum % 10);
            current = current.next;

            if(l1 != null)  l1 = l1.next;
            if(l2 != null)  l2 = l2.next;

        }
        return dummy.next;
    }

}
