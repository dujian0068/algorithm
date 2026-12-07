package cn.bmilk.hot100;

import java.util.Objects;

public class Hot25_HasCycle {
    public boolean hasCycle(ListNode head) {
        if(null == head || head.next == null){
            return false;
        }

        ListNode quick = head.next;
        ListNode slow = head;
        while (slow != null  && quick != null){
            if(quick == slow){
                return true;
            }
            quick = quick.next;
            if(quick == null){
                return false;
            }
            quick = quick.next;
            slow = slow.next;
        }
        return false;
    }

    private static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
        }
    }
}
