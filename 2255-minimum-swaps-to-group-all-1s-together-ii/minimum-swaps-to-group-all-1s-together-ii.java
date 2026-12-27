class Solution {
    public int minSwaps(int[] nums) {
        int count1 = 0 ;
        for(int x : nums){
            count1+=x;
        }
        int curr = 0 ;
        for(int i = 0 ; i < count1 ; i++ ){
            if(nums[i]==1){
                curr++;
            }
        }
        int max = curr ;
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i]==1){
                curr--;
            }
            if(nums[(i+count1)%nums.length]==1){
                curr++;
            }
            max = Math.max(curr,max);
        }

        return count1-max;
    }
}