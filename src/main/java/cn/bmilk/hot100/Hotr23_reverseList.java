package cn.bmilk.hot100;

public class Hotr23_reverseList {
    public ListNode reverseList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode p = head;
        ListNode pNext = head.next;
        ListNode tmp = null;
        while (null != pNext){
            tmp = pNext.next;
            pNext.next = p;
            p = pNext;
            pNext = tmp;
        }

        head.next = null;
        return p;

    }

    private class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
        }
        ListNode(int val, ListNode next){
            this.val = val;
            this.next = next;
        }
    }
}
