class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        for(int index = 0; index < nums.length; index++) {
            long min = (long)nums[index];
            long max = (long) nums[index];
            
            for(int right = index; right < nums.length; right++) {
                max = Math.max(max, (long)nums[right]);
                min = Math.min(min, (long) nums[right]);
                ans += max - min;
            }
        }

        return ans;
    }
}