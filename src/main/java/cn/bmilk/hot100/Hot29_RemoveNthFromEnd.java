package cn.bmilk.hot100;

public class Hot29_RemoveNthFromEnd {

    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode p = new ListNode();
        p.next = head;
        ListNode quick = p;
        while (n >0  && quick != null){
            quick = quick.next;
            n--;
        }
        ListNode slow = p;
        while (quick.next != null){
            quick = quick.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return p.next;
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
