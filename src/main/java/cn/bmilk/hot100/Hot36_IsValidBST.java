package cn.bmilk.hot100;

import java.util.ArrayList;
import java.util.List;

public class Hot36_IsValidBST {

    public boolean isValidBST(TreeNode root) {

        List<Integer> list = new ArrayList<>();
        mid(root, list);
        for (int i =1; i< list.size(); i++){
            if(list.get(i) <= list.get(i-1)){
                return false;
            }
        }
        return true;

    }

    public void mid(TreeNode root, List<Integer> list){
        if(null == root ){
            return ;
        }
        mid(root.left, list);
        list.add(root.val);
        mid(root.right, list);
    }




    public boolean isValidBST2(TreeNode root) {
        return mid2(root, new long[]{Long.MIN_VALUE});
    }

    public boolean mid2(TreeNode root, long[] tmp){
        if(root == null ){
            return true;
        }

        if(!mid2(root.left, tmp)){
            return false;
        }

        if(tmp[0] >= root.val){
            return false;
        }
        tmp[0] = root.val;
        if(!mid2(root.right, tmp)) {
            return false;
        }
        return true;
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
