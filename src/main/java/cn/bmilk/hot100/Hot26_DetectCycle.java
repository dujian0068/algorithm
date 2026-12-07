package cn.bmilk.hot100;

import java.util.List;

public class Hot26_DetectCycle {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head, quick = head;
        while (quick != null && quick.next != null){
            quick= quick.next.next;
            slow = slow.next;
            if(quick==slow){
                break;
            }
        }
        if(quick == null || quick.next == null){
            return null;
        }
        quick = head;
        while (quick!= slow){
            quick= quick.next;
            slow = slow.next;
        }
        return slow;
    }

    private static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
        }
    }
}
