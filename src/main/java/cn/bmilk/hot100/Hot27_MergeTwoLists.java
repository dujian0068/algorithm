package cn.bmilk.hot100;

import java.util.List;

public class Hot27_MergeTwoLists {

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(null == list1) return list2;
        if(null == list2) return list1;
        ListNode head = new ListNode();
        ListNode p = head;
        while (list1 != null && list2!=null){
            if(list1.val >= list2.val){
                p.next = list2;
                list2 = list2.next;
            }else {
                p.next = list1;
                list1 = list1.next;
            }
            p = p.next;
        }
        p.next = list1 == null? list2 : list1;
        return head.next;
    }

    private static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
        }
        ListNode() {}
    }
}
