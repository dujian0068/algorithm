package cn.bmilk.hot100;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Hot35_InorderTraversal {

    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        inorderTraversal(root, res);
        return res;
    }
    public void inorderTraversal(TreeNode root, List<Integer> res) {
        if(root == null){
            return;
        }
        inorderTraversal(root.left, res);
        res.add(root.val);
        inorderTraversal(root.right, res);
    }


    public List<Integer> inorderTraversal2(TreeNode root) {
        if(null == root){
            return new ArrayList<>();
        }
        List<Integer> res = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()){
            TreeNode peek = stack.peek();
            if(peek.left != null){
                stack.push(peek.left);
                peek.left = null;
            }else {
                TreeNode pop = stack.pop();
                res.add(pop.val);
                if(pop.right != null){
                    stack.add(pop.right);
                }
            }

        }
        return res;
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
