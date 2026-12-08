package cn.bmilk.hot100;

public class Hot31_ReverseKGroup {

    public static void main(String[] args) {
        ListNode node5 = new ListNode(5);
        ListNode node4 = new ListNode(4, node5);
        ListNode node3 = new ListNode(3,node4);
        ListNode node2 = new ListNode(2, node3);
        ListNode node1 = new ListNode(1, node2);
        Hot31_ReverseKGroup hot31ReverseKGroup = new Hot31_ReverseKGroup();
        ListNode listNode = hot31ReverseKGroup.reverseKGroup(node1, 2);
        while (listNode!= null){
            System.out.println(listNode.val);
            listNode = listNode.next;
        }
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode p = head;
        ListNode nextHead = head;
        ListNode curHead = head;
        ListNode res = new ListNode();
        ListNode resP = res;
        while (p != null){
            curHead = nextHead;
            int i =1;
            while ( p!= null && i < k){
                p = p.next;
                i++;
            }
            if(p==null){
                resP.next = curHead;
                break;
            }else {
                nextHead = p.next;
                p.next = null;
            }
            ListNode reverse = reverse(curHead);
            resP.next = reverse;
            while (resP.next != null){
                resP= resP.next;
            }
            p = nextHead;
        }
        return res.next;
    }

    private ListNode reverse(ListNode head){
        if(null == head || head.next == null){
            return head;
        }

        ListNode p1 = head;
        ListNode p2 = head.next;
        p1.next = null;
        ListNode tmp = null;
        while (null != p2){
            tmp = p2.next;
            p2.next = p1;
            p1= p2;
            p2= tmp;
        }
        return p1;
    }
    private static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
        }
        ListNode(int val,ListNode next ){
            this.val = val;
            this.next = next;
        }
        ListNode() {}
    }
}
