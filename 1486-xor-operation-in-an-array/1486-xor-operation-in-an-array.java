class Solution {
    public int xorOperation(int n, int start) {
        int[] ans = new int[n];
        int xor = 0;
        for(int i=0;i<n;i++){
            xor = xor ^ (start + 2*i);
        }
        // for(int num:ans){
        //    xor = xor^num;
        // }
        return xor;
    }
}