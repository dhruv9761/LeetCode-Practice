class Solution {
    public int sumofsquareofdigit(int n){
        int sum = 0;
        while(n!=0){
            int dig = n%10;
            n = n/10;
            sum = sum + (dig*dig);
        }
        return sum;
    }
    public boolean isHappy(int n) {
        int slow = n;
        int fast = n;
        do{
            slow=sumofsquareofdigit(slow);
            fast=sumofsquareofdigit(sumofsquareofdigit(fast));
        }
        while(slow!=fast);
        return slow==1;
    }
}