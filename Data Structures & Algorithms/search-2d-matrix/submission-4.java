class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int low = 0;
        int high = matrix.length-1;

        while(low<=high){
            int mid = low + (high-low)/2;
            if(matrix[mid][0]<target && matrix[mid][matrix[mid].length-1]>target) break;
            else if(matrix[mid][0]>target) high = mid-1;
            else low = mid+1;
        }

        int row = (high+low)/2;
        int left = 0;
        int right = matrix[row].length-1;
        while(left<=right){
            int mid = left + (right-left)/2;
            if(target==matrix[row][mid]) return true;
            else if(target<matrix[row][mid]) right = mid-1;
            else left = mid+1;
        }
        return false;
    }
}
