package cn.bmilk.hot100;

public class Hot48_SearchMatrix {

    public boolean searchMatrix(int[][] matrix, int target) {
        if(null == matrix || matrix.length == 0){
            return false;
        }
        int row = matrix.length;
        int col = matrix[0].length;

        int i = 0, j = col-1;
        while (i <row && j>=0){
            if(matrix[i][j] == target){
                return true;
            }
            if(matrix[i][j] > target){
                j--;
            }else {
                i++;
            }
        }
        return false;
    }


    public boolean searchMatrix2(int[][] matrix, int target) {
        if(matrix== null || matrix.length == 0){
            return false;
        }
        int right = matrix.length * matrix[0].length -1;
        int left = 0;
        while (left <= right){
            int mid = (right -left)/2 +left;
            if(get(matrix, mid) == target){
                return true;
            }
            if(get(matrix,mid) > target){
                right = mid-1;
            }else {
                left = mid+1;
            }
        }
        return false;
    }

    private int get(int[][] matrix, int index){
        int col = matrix[0].length;
        int i = index/col;
        int j = index % col;
        return matrix[i][j];
    }
}
