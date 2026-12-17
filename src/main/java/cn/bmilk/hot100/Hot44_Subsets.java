package cn.bmilk.hot100;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Hot44_Subsets {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i<=nums.length; i++){
            dfs(nums, list, i,-1, res);
        }

        return res;

    }

    public void dfs(int[] nums, List<Integer> list, int k, int start, List<List<Integer>> res ){
        if(list.size() == k){
            res.add(new ArrayList<>(list));
            return;
        }
        for (int i = start+1; i< nums.length; i++){
            list.add(nums[i]);
            dfs(nums, list, k, i, res);
            list.removeLast();
        }
    }
}
