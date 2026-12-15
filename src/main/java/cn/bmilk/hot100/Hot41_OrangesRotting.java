package cn.bmilk.hot100;

import java.util.LinkedList;
import java.util.Queue;

public class Hot41_OrangesRotting {
    public static void main(String[] args) {
        Hot41_OrangesRotting  hot41OrangesRotting = new Hot41_OrangesRotting();
        int[][] grid = new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        hot41OrangesRotting.orangesRotting(grid);
    }

    int[][] m =null;
    public int orangesRotting(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        m = new int[row][col];
        for (int i = 0; i< row; i++){
            for (int j = 0; j< col; j++){
                m[i][j] = Integer.MAX_VALUE;
            }
        }
        for (int i = 0; i< row; i++){
            for (int j = 0; j< col; j++){
                if(grid[i][j] == 2){
                    m[i][j] = 0;
                    orangesRotting(grid, i+1,j, row, col, 1);
                    orangesRotting(grid, i,j+1, row, col, 1);
                    orangesRotting(grid, i-1,j, row, col, 1);
                    orangesRotting(grid, i,j-1, row, col, 1);
                }
            }
        }
        int res = 0;
        for (int i = 0; i< row; i++){
            for (int j = 0; j< col; j++){
                if(grid[i][j] == 1 && m[i][j] == Integer.MAX_VALUE){
                    return -1;
                }
                if(m[i][j] != Integer.MAX_VALUE){
                    res = Math.max(res, m[i][j]);
                }
            }
        }
        return res;

    }

    public void orangesRotting(int[][] grid, int i, int j, int row, int col, int time){
        if(i<0 || j<0 || i>=row || j >= col || grid[i][j] != 1){
            return;
        }
        if(m[i][j] == Integer.MAX_VALUE){
            m[i][j] = time;
        }else if(time >= m[i][j]){
            return;
        }else {
            m[i][j] = time;
        }
        grid[i][j] = 2;
        orangesRotting(grid, i+1,j, row, col, time+1);
        orangesRotting(grid, i,j+1, row, col, time+1);
        orangesRotting(grid, i-1,j, row, col, time+1);
        orangesRotting(grid, i,j-1, row, col, time+1);
        grid[i][j] = 1;
    }



    public int orangesRotting2(int[][] grid) {
        int res =0;
        if(null == grid || grid.length ==0 ){
            return res;
        }
        Queue<int[]> queue = new LinkedList<>();
        int row = grid.length;
        int col = grid[0].length;
        for (int i =0; i<row; i++){
            for (int j = 0 ;j<col; j++){
                if(grid[i][j] == 2){
                    queue.add(new int[]{i ,j});
                }
            }
        }

        while (!queue.isEmpty()){
            int size = queue.size();
            boolean has = false;
            while (size>0){
                int[] poll = queue.poll();
                int i = poll[0];
                int j = poll[1];
                if(i +1 < row && grid[i+1][j] == 1){
                    grid[i+1][j]=2;
                    queue.add(new int[]{i+1, j});
                    has = true;
                }
                if(i -1 >= 0 && grid[i-1][j] == 1){
                    grid[i-1][j]=2;
                    queue.add(new int[]{i-1, j});
                    has = true;
                }

                if(j +1 < col && grid[i][j+1] == 1){
                    grid[i][j+1]=2;
                    queue.add(new int[]{i, j+1});
                    has = true;
                }
                if(j -1 >= 0 && grid[i][j-1] == 1){
                    grid[i][j-1]=2;
                    queue.add(new int[]{i, j-1});
                    has = true;
                }
                size--;
            }
            if(has) res++;
        }

        for (int i =0; i<row; i++){
            for (int j = 0 ;j<col; j++){
                if(grid[i][j] == 1){
                    return -1;
                }
            }
        }
        return res;
    }


}
