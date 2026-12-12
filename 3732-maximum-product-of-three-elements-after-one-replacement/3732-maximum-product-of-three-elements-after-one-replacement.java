class Solution {
    public long maxProduct(int[] nums) {
        int[] temp=new int[3];
        long ans=1;
        Arrays.sort(nums);
        int left=0;
        int right=nums.length-1;
        int count=0;
        while(left<=right){
            if(Math.abs(nums[left])<=Math.abs(nums[right])){
                temp[count]=Math.abs(nums[right]);
                right--;
            } else if(Math.abs(nums[left])>Math.abs(nums[right])){
                temp[count]=Math.abs(nums[left]);
                left++;
            }
            count++;
            if(count==3){
                break;
            }
        }
        ans = 100000L*temp[0]*temp[1];
        return ans;
    }
}