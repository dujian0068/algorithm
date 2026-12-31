package cn.bmilk.hot100;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Hot61_PartitionLabels {
    public List<Integer> partitionLabels(String s) {
        Map<Character, int[]> map = new HashMap<>();

        for (int i =0; i< s.length(); i++){
            char c = s.charAt(i);
            int[] ints = map.get(c);
            if(ints == null){
                ints = new int[]{i, i};
            }else {
                ints[1] = i;
            }
            map.put(c, ints);
        }

        List<int[]> list = map.values().stream().sorted((a, b) -> Integer.compare(a[0], b[0])).toList();
        List<int[]> merge = new ArrayList<>();
        for (int[] ints : list){
            if(merge.isEmpty()){
                merge.add(ints);
                continue;
            }
            int[] me = merge.getLast();
            if(ints[0] <= me[1]){
                if(ints[1] <= me[1]){
                    continue;
                }
                me[1] = ints[1];
            }else {
                merge.add(ints);
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int[] ints : merge){
            res.add(ints[1] - ints[0] +1);
        }
        return res;

    }
}
