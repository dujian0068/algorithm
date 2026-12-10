package cn.bmilk.hot100;

public class Hot30_MaxDepth {
    int res  = 0;
    public int maxDepth(TreeNode root) {
        search(root, 0);
        return res;
    }
    private void search(TreeNode node, int deep){
        if(null == node){
            res = Math.max(deep, res);
            return;
        }
        search(node.left, deep+1);
        search(node.right, deep+1);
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
