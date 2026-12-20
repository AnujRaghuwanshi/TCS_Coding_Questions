class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        int n = nums.length;
        

        for(int i = 0;  i < n-1; i++){
            int max_ele = nums[i];
            int min_ele = nums[i];
            for(int j = i+1; j < n; j++){
                max_ele = Math.max(max_ele,nums[j]);
                min_ele = Math.min(min_ele,nums[j]);

                ans += (long)(max_ele - min_ele);
            }
        }

        return ans;
    }
}