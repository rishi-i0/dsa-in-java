
class Solution {
    public int uniquePaths(int m, int n) {
        int [][]dp=new int[m][n];
        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return f(m - 1, n -1 ,dp);
    }
 
    int f(int row, int col,int [][]dp) {

        // Base case 1: Starting cell
        if (row == 0 && col == 0) return 1;

        // Base case 2: Out of bounds
        if (row < 0 || col < 0) return 0;
        if(dp[row][col]!=-1){
            return dp[row][col];
        }
        // Recurrence
        int up = f(row - 1, col,dp);
        int left = f(row, col - 1,dp);

        return dp[row][col]= up + left;
    }
}
