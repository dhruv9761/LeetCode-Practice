class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int xor = 0;
        //xor m number save kre n+1 tak as n size h to n tak number hoge
        for(int i=1;i<=n;i++){
            xor = xor^i; //0^1^2^3^..^n
        }
        for(int num:nums){
            xor = xor^num; //0^1^2^3^..^n ye pehle se the now aage ^nums[0].. array k elements, so last m jo missing hoga element vo bach jaega baaki sab cancel ho jaege
        }
        return xor;
    }
}