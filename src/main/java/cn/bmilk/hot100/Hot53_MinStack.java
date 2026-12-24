package cn.bmilk.hot100;

public class Hot53_MinStack {


}

class MinStack{
    Node head;

    public MinStack() {
        head = new Node();
        head.val = Integer.MAX_VALUE;
    }

    public void push(int value) {
        Node node = new Node();
        node.val = value;
        if(head.next == null){
            node.min = value;
        }else {
            node.min = Math.min(node.val, head.next.min);
        }
        node.next = head.next;
        head.next = node;

    }

    public void pop() {
        Node node = head.next;
        head.next = node.next;
        node.next = null;
    }

    public int top() {
        return head.next.val;
    }

    public int getMin() {
        return head.next.min;
    }
}

class Node{
    int val;
    int min;
    Node next;
}
