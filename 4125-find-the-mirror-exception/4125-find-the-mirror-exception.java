class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0; i<nums.length; i++){
            set.add(nums[i]);
        }
        for(int i=0; i<nums.length; i++){
            int temp=0;
            int temp1=0;
            temp=nums[i];
            while(temp != 0){
                temp1 = temp1*10 + temp%10;
                temp=temp/10;
            }
            temp=nums[i];
            if(!set.contains(temp1)){
                return temp;
            }
        }
        return -1;
    }
}