class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> aHashMap = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            if(aHashMap.containsKey(target - nums[i])){
                return new int[]{i, aHashMap.get(target - nums[i])};
            }
            aHashMap.put(nums[i], i);
        }
    return new int[]{};
    }
}