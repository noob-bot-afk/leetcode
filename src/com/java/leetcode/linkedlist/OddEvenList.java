package com.java.leetcode.linkedlist;

public class OddEvenList {
    public static void main(String[] args) {
        ListNode node = new ListNode(1, new ListNode(2, new ListNode(3,new ListNode(4,new ListNode(5)))));
        ListNode.printListNode(oddEvenList(node));
    }

    public static ListNode oddEvenList(ListNode head) {
        if(head == null || head.next == null) return head;

        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = head.next;

        while(even != null && even.next != null){
            // connect odd nodes
            odd.next = even.next;
            odd = odd.next;

            // connect even nodes
            even.next = odd.next;
            even = even.next;
        }
        // attach even list after odd list
        odd.next = evenHead;
        return head;
    }

    public ListNode oddEvenList0(ListNode head) {
        ListNode odd = new ListNode(0);
        ListNode oddDummy = odd;

        ListNode even = new ListNode(0);
        ListNode evenDummy = even;

        int count = 1;
        while(head != null){

            if(count % 2 == 1){
                odd.next = head;
                odd = odd.next;
            }else{
                even.next = head;
                even = even.next;
            }

            head = head.next;
            count++;
        }
        even.next = null;
        odd.next = evenDummy.next;
        return oddDummy.next;
    }
}
