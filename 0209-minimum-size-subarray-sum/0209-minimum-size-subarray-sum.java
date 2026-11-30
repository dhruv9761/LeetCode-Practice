class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int low = 0;
        int high = 0;
        int n = nums.length;
        int sum = 0;
        int minLength = Integer.MAX_VALUE;
        while(high < n){
              sum += nums[high];
              while(sum>=target){
                int windowLength = high-low+1;
                minLength = Math.min(windowLength,minLength);
                //to get low aage to get new subsequence
                sum = sum-nums[low];
                low++;
            }
            high++;  
        } 
        return minLength==Integer.MAX_VALUE ? 0 : minLength;
    }
}