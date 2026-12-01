class Solution {
    public boolean canPartition(int[] arr) {
        int n=arr.length;
        int sum=0;
        for(int i=0;i<n;i++){
         sum+=arr[i];
        }
        if(sum%2!=0) return false ;
        int target=sum/2;
        boolean dp[][]=new boolean [n][target+1];
        for(int ind=0;ind<n;ind++){
            dp[ind][0]=true;
        }
        if(arr[0]<=target){
            dp[0][arr[0]]=true;
        }

       for(int ind=1;ind<n;ind++){
         for(int t=0;t<=target;t++){
          boolean notPick=dp[ind-1][t];
          boolean pick=false;
          if(arr[ind]<=t){
            pick=dp[ind-1][t-arr[ind]];
          } dp[ind][t]=pick || notPick;
        }
       } return dp[n-1][target];


        }
}