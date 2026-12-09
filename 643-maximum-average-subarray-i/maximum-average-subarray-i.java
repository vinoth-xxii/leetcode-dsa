class Solution {
    public int getInitialSum(int[] nums, int k){
        int sum = 0;
        for(int i = 0; i < k; i++){
            sum+=nums[i];
        }
        return sum;
    }

    public double findMaxAverage(int[] nums, int k) {

        int sum = getInitialSum(nums, k);
        double max = sum;
        int i = 0;
        int j = k - 1;
        while(j  < nums.length - 1){
            sum-=nums[i++];
            sum+=nums[++j];
            max = Math.max(max, sum);
        }
        
        return max/k;
    }
}