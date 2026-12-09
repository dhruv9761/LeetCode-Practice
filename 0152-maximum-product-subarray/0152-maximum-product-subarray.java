class Solution {
    public int maxProduct(int[] nums) {
        //max product abhi tak
        int max = nums[0];
        //min product abhi tak
        int min = nums[0];
        //final max ans
        int ans = nums[0];
        for(int i=1;i<nums.length;i++){
            //purana max* current
            int a = nums[i]*max;
            //purana min * current
            int b = nums[i]*min;
            //max update 
            max = Math.max (nums[i], Math.max(a,b));
            //min update
            min = Math.min (nums[i], Math.min(a,b));
            //ans update 
            ans = Math.max(ans,max);
        }
        return ans;
    }
}