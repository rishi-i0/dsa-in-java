class Solution {
    public int longestCommonSubsequence(String s1, String s2) {
        int n=s1.length();
        int m=s2.length();
        int[][] dp=new int[n][m];
        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return f(n-1,m-1,s1,s2,dp);
        
    } int f(int ind1,int ind2,String s1,String s2,int dp[][]){
        if (ind1 < 0 || ind2 < 0){
            return 0;
        }

        if(dp[ind1][ind2]!=-1){
            return dp[ind1][ind2];
        }

        if(s1.charAt(ind1)==s2.charAt(ind2)){
            return 1+f(ind1-1,ind2-1,s1,s2,dp);

        } return dp[ind1][ind2]=Math.max(f(ind1-1,ind2,s1,s2,dp),f(ind1,ind2-1,s1,s2,dp));
    }
}