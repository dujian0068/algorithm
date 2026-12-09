package cn.bmilk.hot100;

import java.util.Arrays;
import java.util.List;

public class Hot33_MergeKLists {
    public ListNode mergeKLists(ListNode[] lists){
        return mergeKLists(Arrays.asList(lists));
    }


    public ListNode mergeKLists(List<ListNode> lists) {
        if(null == lists || lists.size() == 0){
            return null;
        }
        if(lists.size() == 1){
            return lists.get(0);
        }
        int size = lists.size();
        ListNode head1 = mergeKLists(lists.subList(0, size / 2));
        ListNode head2 = mergeKLists(lists.subList(size / 2, size));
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

}
