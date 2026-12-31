class Solution {
    public int maxSubArray(int[] nums) {
       int sum=nums[0];
       int mx=nums[0];
       int n=nums.length;
       for(int i=1;i<n;i++){
        sum=Math.max(nums[i],sum+nums[i]);
        mx=Math.max(sum,mx);
       }
       return mx;
    }
}