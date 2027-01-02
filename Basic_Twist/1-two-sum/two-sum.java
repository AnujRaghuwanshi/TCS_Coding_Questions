class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> hashMap = new HashMap<>();
        int n = nums.length;
        for(int i = 0; i < n; i++){
            int complement = target - nums[i];
            if(hashMap.containsKey(complement)){
                return new int[]{hashMap.get(complement),i};
            }
            hashMap.put(nums[i],i);
        }
        return new int[]{};
    }
}