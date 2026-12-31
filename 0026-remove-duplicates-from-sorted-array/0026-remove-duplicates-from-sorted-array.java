class Solution {
    public int removeDuplicates(int[] nums) {
        int count=1;
        int start=0;
        int end=1;
        while(end<nums.length){
            if(nums[start]!=nums[end]){
                count++;
                start++;
                nums[start]=nums[end];
            }
            end++;
        }
        return count;
    }
}