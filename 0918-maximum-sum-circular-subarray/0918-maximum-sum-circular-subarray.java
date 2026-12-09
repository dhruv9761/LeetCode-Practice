class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int sum = 0;
        int max = nums[0];
        int min = nums[0];
        int totalSum = 0;
        for(int num:nums){
            totalSum+=num;
        }
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            max = Math.max(max,sum);
            if(sum<0) sum=0;
        }
        sum = 0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            min = Math.min(min,sum);
            if(sum>0) sum=0;
        }
        if(max<0) return max;
        return Math.max(max,totalSum-min);
    }
}