class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        //saari value hashseet m add krdi and uniwue value store hui bas
        for(int num : nums){
            set.add(num);
        }
        //1-1 krke reverse check krege ab
        for(int num : nums){
            int rev = 0;
            int temp = num;

            while(temp>0){
                rev = rev*10 + temp%10;
                temp/=10;
            }
            if(!set.contains(rev)){
                return num;
            }
        }
        return -1;
    }
}
    
// class Solution {
//     public int findMirrorException(int[] nums) {
//         int n = nums.length;
//         for(int i=0;i<n;i++){
//             boolean revAvai = false;
//             int rev = 0;
//             int temp = nums[i];
//             while(temp>0){
//             int rem = temp % 10;
//             rev = rev*10 + rem; 
//             temp/=10;
//          }
//             for(int j=0;j<n;j++){
//                 if(nums[j]==rev){
//                     revAvai = true;
//                     break; //rev mil gya to traverse krke kya krna
//                 }
//             }
//             //1 single num jiska rev nhi h , vohi mirror exception hoga surely
//             if(!revAvai) return nums[i];
//         }
//         return -1;
//     }
// }