class Solution {
    public static int maxArea(int[] height) {
        int i = 0;
        int j = height.length - 1;
        int maxarea = 0;
        while(i<j){
            int heightmin = Math.min(height[i], height[j]);
            int width = j - i;
            int area = width * heightmin;
            if (height[i] > height[j]){
                j--;
            }
            else if(height[j] > height[i]){
                i++;
            }
            else{
                j--;
                i++;
            }
            maxarea = Math.max(area, maxarea);
        }
        return maxarea;
    }
}
