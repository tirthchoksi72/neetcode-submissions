class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> output = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i<nums.length-1; i++){
            int left = i+1;
            int right = nums.length-1;
            int target = -(nums[i]);
            if (i>0 && nums[i]==nums[i-1]){
                continue;
            }
            while(left<right){
                if (target> nums[left] + nums[right]){
                    left++;
                }
                else if(target == nums[left] + nums[right]){
                    output.add(List.of(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left - 1]) left++;
                    while (left < right && nums[right] == nums[right + 1]) right--;
                }
                else{
                    right--;
                }
            }
        }
        return output;
    }
}
