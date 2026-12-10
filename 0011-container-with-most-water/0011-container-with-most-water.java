class Solution {
    public int maxArea(int[] height) {
        //2 pointer approach
        int i = 0;
        int j = height.length-1;
        int maxArea = 0;
        while(i<j){
            //distance between boundaries
            int width = j - i;  
            //water to be stored till the shorter height so it doesnt flow
            int h = Math.min(height[i],height[j]);
            //area of that
            int area = h*width;
            //updating maxArea 
            maxArea = Math.max(area,maxArea); // if(area>maxArea){maxArea=area ;}
            //updating boundaries to check further 
            if(height[i]<height[j]){
                i++;
            } 
            else j--;
        }
        return maxArea;
    }
}