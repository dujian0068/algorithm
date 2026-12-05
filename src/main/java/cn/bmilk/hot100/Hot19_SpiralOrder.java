package cn.bmilk.hot100;

import java.util.ArrayList;
import java.util.List;

public class Hot19_SpiralOrder {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();

        int left =0, right = matrix[0].length-1, up =0, down= matrix.length-1;
        int size = matrix.length * matrix[0].length;

        while (res.size() != size){
            for (int i = left; i<= right && res.size() != size; i++){
                res.add(matrix[up][i]);
            }
            up++;
            for (int i = up; i<=down && res.size() != size; i++){
                res.add(matrix[i][right]);
            }
            right--;
            for (int i = right; i>=left && res.size() != size; i--){
                res.add(matrix[down][i]);
            }
            down--;
            for (int i = down; i>=up && res.size() != size; i--){
                res.add(matrix[i][left]);
            }
            left++;

        }

        return res;
    }
}
