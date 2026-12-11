class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int low = 0;
        int high = arr.length-1;
        int res = -1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(arr[mid]<arr[mid+1]){  //up-up
            low=mid+1;
            }
            else { //low low 
            res = mid;  //result store
            high = mid-1; //check for chota low
            }
        }
        return res;
    }
}