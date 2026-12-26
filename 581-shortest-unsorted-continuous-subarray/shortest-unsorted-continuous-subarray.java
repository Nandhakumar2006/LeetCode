class Solution {
    public int findUnsortedSubarray(int[] nums) {
        if(nums.length==1) return 0 ;
        int[] temp2 = nums.clone();
        Arrays.sort(temp2);
       
       int left = 0 ;
       int right = nums.length -1 ;
       int countleft = 0 ;
       int countright = 0 ;

       while(left<nums.length){
        if(nums[left]==temp2[left]){
            countleft++;
            left++;
        }
        else{
            break;
        }
        if(left==nums.length-1){
            return 0 ;
        }
       }

        while(right>=0){
        if(nums[right]==temp2[right]){
            countright++;
           right--;
        }
        else{
            break;
        }
       }
    int ans =  nums.length - (countright + countleft) ;
    return ans;
}
}