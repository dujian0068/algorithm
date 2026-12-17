package cn.bmilk.hot100;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Hot43_Permute {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        boolean[] use = new boolean[nums.length];
        List<Integer> tmpList = new ArrayList<>();
        bfs(nums, use, tmpList, res);
        return res;
    }

    private void bfs(int[] nums, boolean[] use, List<Integer> tmpList, List<List<Integer>> res){
        if(tmpList.size() == nums.length){
            res.add(new ArrayList<>(tmpList));
            return;
        }
        for (int i = 0; i<nums.length; i++){
            if(use[i]){
                continue;
            }
            use[i] = true;
            tmpList.add(nums[i]);
            bfs(nums, use, tmpList, res);
            use[i] = false;
            tmpList.removeLast();
        }
    }
}
