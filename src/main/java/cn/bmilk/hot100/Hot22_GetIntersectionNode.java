package cn.bmilk.hot100;

public class Hot22_GetIntersectionNode {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode p1 = headA;
        ListNode p2 = headB;
        boolean swap1=false;
        boolean swap2 = false;
        while (true){
            if(swap1 && swap2 && (p1 == null || p2 == null)){
                return null;
            }
            if(p1==p2){
                return p1;
            }
            if(p1 != null) {
                p1 = p1.next;
            }else {
                p1 = headB;
                swap1 = true;
            }
            if(p2 != null){
                p2 = p2.next;
            }else {
                p2=headA;
                swap2 = true;
            }
        }
    }


    private class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
        }
    }

}
