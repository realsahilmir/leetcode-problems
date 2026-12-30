public class Searcha2DMatrixII240 {
    //solution-1 staircase search t.c: O(m+n) s.c: O(1)
    class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0;
        int col = matrix[0].length-1;
        while(row<matrix.length && col>=0){
            if(matrix[row][col]==target){
                return true;
            }
            else if(target<matrix[row][col]){
                col--;
            }else{
                row++;
            }
        }
        return false;
    }
}
}
