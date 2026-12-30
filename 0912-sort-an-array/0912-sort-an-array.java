
class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }
    void mergeSort(int[] arr, int low, int high) {
        // Base condition
        if (low >= high) {
            return;
        }
        int mid = low + (high - low) / 2;
        // Divide into two halves
        mergeSort(arr, low, mid);
        mergeSort(arr, mid + 1, high);
        // Merge both sorted halves
        merge(arr, low, mid, high);
    }
    void merge(int[] arr, int low, int mid, int high) {
        int[] temp = new int[high - low + 1];
        int i = low;
        int j = mid + 1;
        int k = 0;
        // Compare elements from both halves
        while (i <= mid && j <= high) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        // Copy remaining left elements
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        // Copy remaining right elements
        while (j <= high) {
            temp[k++] = arr[j++];
        }
        // Copy sorted elements back
        for (int x = 0; x < temp.length; x++) {
            arr[low + x] = temp[x];
        }
    }
}
