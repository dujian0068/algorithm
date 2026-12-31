package cn.bmilk.hot100;

import java.util.ArrayList;
import java.util.List;

public class Hot63_Generate {

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>());
        res.getFirst().add(1);
        for (int i =1; i< numRows; i++){
            List<Integer> tmp = new ArrayList<>();
            tmp.add(1);
            for (int j = 1; j<i ; j++){
                tmp.add(res.getLast().get(j-1) + res.getLast().get(j));
            }
            tmp.add(1);
            res.add(tmp);
        }
        return res;
    }
}
