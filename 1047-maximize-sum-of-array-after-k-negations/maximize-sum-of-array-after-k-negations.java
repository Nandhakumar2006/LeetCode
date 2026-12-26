class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        int sum = 0 ;
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));
        for(int i = 0 ; i < nums.length && k>0 ; i++){
            if(nums[i]<0){
                nums[i]=-nums[i];
                //System.out.println(nums[i]);
                k--;
            }
        }
        System.out.println(Arrays.toString(nums));
        System.out.println(k);
        if(k!=0){
            Arrays.sort(nums);
            if(k%2==1){
                nums[0]=-nums[0];
            }
        }
        System.out.println(Arrays.toString(nums));
        for(int i = 0 ; i < nums.length ; i++ ){
            sum+=nums[i];
        }

        return sum;
    }
}