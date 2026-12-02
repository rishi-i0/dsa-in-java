
class Solution {
    public int change(int target, int[] coins) {

        int n = coins.length;

       int dp[][]=new int[n][target+1];

        // Base case for if(target==0) return 1;
        for(int i=0;i<n;i++){
            dp[i][0]=1;
        }

        
    //    if(ind==0){
    //     if(target%coins[0]==0){
    //         return 1;
    //     }else return 0;
    //    } for this base 
        for(int t=0;t<=target;t++){
            if(t%coins[0]==0){
                dp[0][t]= 1;
            }else dp[0][t]= 0;
        }

    for(int i=1;i<n;i++){
        for(int t=1;t<=target;t++){
            int notPick=dp[i-1][t];
            int pick=0;
            if(coins[i]<=t){
                pick=dp[i][t-coins[i]];
            } dp[i][t]=pick+notPick;
        }
    } return dp[n-1][target];
    }
}