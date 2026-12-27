class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int[] copy = nums.clone();
        Arrays.sort(copy);
        if(Arrays.equals(nums,copy)){
            return 0;
        }
        int left = 0 ;
        int right = nums.length - 1;
        while(left < nums.length){
            if(nums[left]!=copy[left]) break;
            left++;
        }
        while(right>=0){
            if(nums[right]!=copy[right]) break;
            right--;
        }

        return right-left+1;
    }
}