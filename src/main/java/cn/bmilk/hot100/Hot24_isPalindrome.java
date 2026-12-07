package cn.bmilk.hot100;

public class Hot24_isPalindrome {
    public static void main(String[] args) {
        ListNode node1 = new ListNode(1);
        ListNode node2 = new ListNode(2, node1);
        ListNode node3 = new ListNode(2, node2);
        ListNode head = new ListNode(1, node3);

        Hot24_isPalindrome hot24IsPalindrome = new Hot24_isPalindrome();
        boolean palindrome = hot24IsPalindrome.isPalindrome(head);
        System.out.println(palindrome);
    }

    public boolean isPalindrome(ListNode head) {
        int count = 0;
        ListNode p = head;
        while (p != null){
            count++;
            p = p.next;
        }

        int half = count%2 == 1? (count+1) /2 : count/2;
        p = head;
        while (half>1){
            p =p.next;
            half--;
        }

        ListNode head2 = p.next;
        p.next = null;
        head2 = reverseList(head2);

        ListNode p2 = head2;
        p = head;
        while (p2 != null && p != null ){
            if(p.val != p2.val){
                return false;
            }
            p = p.next;
            p2 = p2.next;
        }

        if(p == null && p2==null){
            return true;
        }
        if(p2 == null &&p.next == null){
            return true;
        }
        return false;
    }

    private ListNode reverseList(ListNode head){
        if( null == head || null == head.next){
            return head;
        }
        ListNode p = head;
        ListNode p1 = head.next;
        while (null != p1){
            ListNode tmp = p1.next;
            p1.next = p;
            p = p1;
            p1 = tmp;

        }
        head.next = null;
        return p;
    }


    private static class ListNode{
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
