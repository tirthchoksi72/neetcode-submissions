class Solution {
    public int trap(int[] height) {
        int[] prefix = new int[height.length];
        int[] suffix = new int[height.length];
        int prefixMax = 0;
        int suffixMax = 0;
        for (int i = 0; i<height.length ; i++){
            prefixMax = Math.max(prefixMax, height[i]);
            prefix[i] = prefixMax;
        }
        for (int i = height.length - 1; i>=0 ; i--){
            suffixMax = Math.max(suffixMax, height[i]);
            suffix[i] = suffixMax;
        }
        int totalsum = 0;
        for (int i = 0; i<height.length; i++){
            totalsum += Math.min(prefix[i], suffix[i]) - height[i];
        }
        return totalsum;
    }
}
