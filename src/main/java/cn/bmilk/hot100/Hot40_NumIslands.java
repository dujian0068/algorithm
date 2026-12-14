package cn.bmilk.hot100;

public class Hot40_NumIslands {
    public int numIslands(char[][] grid) {
        int res = 0;
        int row = grid.length;
        int col = grid[0].length;
        for (int i =0; i < row; i++){
            for (int j =0; j< col; j++){
                if(grid[i][j] == '1'){
                    res++;
                    update(grid, i, j, row, col);
                }
            }
        }
        return res;
    }

    public void update(char[][] grid, int i, int j, int row, int col){
        if(i<0 || j<0 || i>= row || j >= col || grid[i][j] != '1'){
            return;
        }
        grid[i][j] = '2';
        update(grid, i+1, j, row, col);
        update(grid, i,j+1, row, col);
        update(grid, i-1, j , row, col);
        update(grid, i, j-1, row, col);
    }
}
