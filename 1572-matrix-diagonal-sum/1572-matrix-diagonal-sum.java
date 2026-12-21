class Solution {
    public int diagonalSum(int[][] arr){
        int s = 0;
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length; j++){
                if(i == j || i + j == arr.length - 1){
                    s += arr[i][j];
                }
            }
        }
        return s;
    }
}