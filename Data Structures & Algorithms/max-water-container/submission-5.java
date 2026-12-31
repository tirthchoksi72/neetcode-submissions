class Solution {
    public static int maxArea(int[] height) {
        int i = 0;
        int j = height.length - 1;
        int maxarea = 0;
        int minHeight = 0;
        while (i<j){
            int width = j - i;
            int area = Math.min(height[i], height[j]) * width;
            maxarea = Math.max(area, maxarea);
            if (height[i]<height[j]){
                i++;
            }
            else if (height[i]>height[j]){
                j--;
            }
            else{
                i++;
                j--;
            }
        }
        return maxarea;
    }
}
