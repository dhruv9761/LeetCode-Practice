class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        // step 1 - transpose 
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                // swap function
                int temp = matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]= temp;
            }
        }
        //step 2 - reverse row 1 and 3
        for(int row=0;row<n;row++){
            int startCol = 0;
            int endCol = n-1;
            while(startCol<endCol){
                int temp = matrix[row][startCol];
                matrix[row][startCol]= matrix[row][endCol];
                matrix[row][endCol]= temp;
                startCol++;
                endCol--;
            }
        }
    }
}
