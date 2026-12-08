class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long prefix=0;
        long suffix=0;
        long ans=Long.MAX_VALUE;
        int index=0;
        for(int i=0; i<n; i++) {
            suffix += nums[i];
        }
        for(int i=0; i<n; i++) {
            prefix += nums[i];
            suffix -= nums[i];
            long temp = prefix/(i+1);
            long temp2 = 0;
            if(n-i-1 != 0) {
                temp2 = suffix/(n-i-1);
            }
            long avg = Math.abs(temp-temp2);
            if(avg<ans) {
                ans = avg;
                index = i;
            }
        }
        return index;
    }
}
