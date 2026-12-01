class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
        //sum create krte
        sum = sum + nums[i];
        //max check and update krte
        maxSum = Math.max(maxSum,sum);
        //sum check krte -ve or not
        if(sum<0) sum=0;
        }
        return maxSum;
    }
}