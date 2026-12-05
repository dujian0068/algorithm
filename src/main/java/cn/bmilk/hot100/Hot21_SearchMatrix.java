package cn.bmilk.hot100;

public class Hot21_SearchMatrix {
    public static void main(String[] args) {
        Hot21_SearchMatrix hot21SearchMatrix = new Hot21_SearchMatrix();
        hot21SearchMatrix.searchMatrix(new int[][]{{5,6,10,14},{6,10,13,18}, {10,13,18,19}}, 14);
    }
    public boolean searchMatrix(int[][] matrix, int target) {
        if(null == matrix || matrix.length ==0 ){
            return false;
        }
        int row = matrix.length-1;
        int col = matrix[0].length-1;
        int i =0, j = col;
        while (i<=row && j >=0){
            if(matrix[i][j] == target){
                return true;
            }
            if(matrix[i][j] < target){
                i++;
            }else {
                j--;
            }
        }
        return false;
    }
}
