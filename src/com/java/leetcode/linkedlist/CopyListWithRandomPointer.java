package com.java.leetcode.linkedlist;

import java.util.HashMap;
import java.util.Map;

public class CopyListWithRandomPointer {

   public static class Node {
        int val;
        Node next;
        Node random;

        public Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }

    public Node copyRandomList1(Node head) {
        if (head == null) {
            return null;
        }

        Map<Node, Node> map = new HashMap<>();

        Node curr = head;

        while (curr != null) {
            map.put(curr, new Node(curr.val));
            curr = curr.next;
        }

        curr = head;

        while (curr != null) {
            Node copy = map.get(curr);

            copy.next = map.get(curr.next);
            copy.random = map.get(curr.random);

            curr = curr.next;
        }

        return map.get(head);
    }



    public static Node copyRandomList2(Node head) {
        if (head == null) {
            return null;
        }

        Node curr = head;

        // Step 1: insert copied nodes
        while (curr != null) {
            Node copy = new Node(curr.val);

            copy.next = curr.next;
            curr.next = copy;

            curr = copy.next;
        }

        // Step 2: assign random pointers
        curr = head;

        while (curr != null) {
            if (curr.random != null) {
                curr.next.random = curr.random.next;
            }

            curr = curr.next.next;
        }

        // Step 3: separate lists
        Node dummy = new Node(0);
        Node copyCurr = dummy;

        curr = head;

        while (curr != null) {
            Node copy = curr.next;

            curr.next = copy.next;
            copyCurr.next = copy;

            copyCurr = copy;
            curr = curr.next;
        }

        return dummy.next;
    }
}
