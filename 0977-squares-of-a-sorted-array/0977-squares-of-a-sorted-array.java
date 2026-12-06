class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        int start = 0, end = n - 1;

        for(int i = n - 1; i >= 0; i--) {
            int j = Math.abs(nums[start]);
            int k = Math.abs(nums[end]);

            if(j > k) {
                ans[i] = j * j;
                start++;
            } else {
                ans[i] = k * k;
                end--;
            }
        }

        return ans;
    }
}