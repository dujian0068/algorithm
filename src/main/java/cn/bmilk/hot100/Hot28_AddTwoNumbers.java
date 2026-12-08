package cn.bmilk.hot100;

public class Hot28_AddTwoNumbers {

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {


        if(null == l1 || (0 == l1.val && l1.next == null )) return l2;
        if(null == l2 || (0 == l2.val && l2.next== null )) return l1;

        ListNode head = new ListNode();

        ListNode p = head;
        int tmp =0;

        while (l1 != null && l2 != null){
            p.next = new ListNode((l1.val + l2.val + tmp) % 10);
            tmp = (l1.val + l2.val + tmp) / 10;
            p = p.next;
            l1 = l1.next;
            l2 = l2.next;
        }
        p.next = l1 == null ? l2 : l1;

        while (null != p.next && tmp != 0){
            p = p.next;
            int sum = p.val + tmp;
            p.val = sum %10;
            tmp = sum / 10;
        }

        if(tmp != 0){
            p.next = new ListNode(tmp);
        }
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
