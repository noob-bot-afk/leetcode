package com.java.leetcode.linkedlist;

import java.util.HashMap;
import java.util.Map;

public class RemoveNthNodeFromEndofList {


    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode fast = dummy;
        ListNode slow = dummy;

        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        while(fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;
        return dummy.next;
    }


    public ListNode removeNthFromEnd0(ListNode head, int n) {
        Map<Integer, ListNode> map = new HashMap<>();
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode curr = head;
        int count = 0;

        while(curr != null) {
            map.put(count, curr);
            curr = curr.next;
            count++;
        }

        int index = map.size() - n;
        ListNode toRemovedNode = map.get(index);
        ListNode prevNode = index <= 0 ? null : map.get(index - 1);

        if(prevNode != null) {
            prevNode.next = toRemovedNode.next;
            return dummy.next;
        }else{
            return toRemovedNode.next;
        }
    }






}
