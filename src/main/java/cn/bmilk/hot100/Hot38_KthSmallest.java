package cn.bmilk.hot100;

public class Hot38_KthSmallest {
    private int res = Integer.MIN_VALUE;
    private int count = 0;
    private int k;
    boolean end = false;
    public int kthSmallest(TreeNode root, int k) {
        this.k = k;
        mid(root);
        return res;
    }

    public void  mid(TreeNode root){
        if(end) return;
        if(root == null){
            return;
        }
        mid(root.left);
        update(root);
        mid(root.right);
    }

    private void update(TreeNode node){
        if(count == k){
            end = true;
            return;
        }
        res = node.val;
        count++;
    }

    private class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }
}

