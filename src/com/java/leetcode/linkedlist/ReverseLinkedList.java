package com.java.leetcode.linkedlist;

import com.java.leetcode.tree.WordDictionary;

import java.util.ArrayDeque;
import java.util.Deque;

public class ReverseLinkedList {
    public static void main(String[] args) {
        ListNode node = new ListNode(1,new ListNode(2,new ListNode(3,new ListNode(4))));
        ListNode.printListNode(reverseList(node));
    }

    public static ListNode reverseList(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;

        while(curr != null){
            ListNode next = curr.next; // save next
            curr.next = prev; // reverse pointer
            prev = curr;      // move pre
            curr = next;      // move curr
        }

        return prev;
    }


    public static ListNode reverseList0(ListNode head) {
        if(head == null) return null;
        Deque<ListNode> stack = new ArrayDeque<>();

        while(head != null){
            stack.push(head);
            head = head.next;
        }

        ListNode newHead = stack.pop();
        ListNode dummy = newHead;
        while(!stack.isEmpty()) {
            newHead.next = stack.pop();
            newHead = newHead.next;
        }
        newHead.next = null;
        return dummy;
    }




}
