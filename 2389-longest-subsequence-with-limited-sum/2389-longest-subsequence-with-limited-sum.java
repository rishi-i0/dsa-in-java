class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        int n=nums.length;
        Arrays.sort(nums);
        int []prefix=new int [n];
         prefix[0]=nums[0];
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }
        int ans[]=new int [queries.length];
        
        for(int i=0;i<queries.length;i++){
           ans[i]=binarySearch(prefix,queries[i]);
        } return ans;
        
    } int binarySearch(int []prefix,int budget){
        int left=0;int right=prefix.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(prefix[mid]<=budget){
                left=mid+1;
            }else{
                right=mid-1;
            } 
        }return right+1;
    }
}