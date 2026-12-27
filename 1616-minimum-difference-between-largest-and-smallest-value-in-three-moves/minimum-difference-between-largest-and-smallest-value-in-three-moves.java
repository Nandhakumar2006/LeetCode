class Solution {
    public int minDifference(int[] nums) {
        if(nums.length<=4) return 0 ;
        Arrays.sort(nums);
        int min = Integer.MAX_VALUE;
        for(int i = 0 ; i <= 3 ; i++){
            int diff = nums[nums.length-4+i] - nums[i];
            min = Math.min(min,diff);
        }
        return min;
    }
}