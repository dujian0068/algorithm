package cn.bmilk.hot100;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Hot32_SortList {
    public ListNode sortList(ListNode head) {
        List<ListNode> listNodes = new ArrayList<>();
        while (head != null){
            listNodes.add(head);
            head = head.next;
        }

        listNodes.sort((o1, o2)->o1.val - o2.val);

        head = new ListNode();
        ListNode p = head;
        for (ListNode node : listNodes){
            p.next = node;
            p = p.next;
            p.next = null;
        }
        return head.next;
    }

    private static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
        }
        ListNode(int val, ListNode next ){
            this.val = val;
            this.next = next;
        }
        ListNode() {}
    }


    public ListNode sortList2(ListNode head) {
        if(null== head.next){
            return head;
        }
        ListNode p = new ListNode(0, head);
        ListNode quick = p;
        ListNode slow = p;
        while (quick.next != null){
            slow = slow.next;
            quick = quick.next.next;
        }
        ListNode head1 = sortList2(slow.next);
        slow.next = null;
        ListNode head2 = sortList2(head);
        return merge(head1, head2);
    }

    private ListNode merge(ListNode head1, ListNode head2){
        ListNode head = new ListNode();
        ListNode p = head;
        while (head1 != null && head2!= null){
            if(head1.val <= head2.val){
                p.next = head1;
                head1 = head1.next;
            }else {
                p.next = head2;
                head2 = head2.next;
            }
            p = p.next;
        }
        if(head1 != null){
            p.next = head1;
        }else {
            p.next = head2;
        }
        return head.next;

    }
}
