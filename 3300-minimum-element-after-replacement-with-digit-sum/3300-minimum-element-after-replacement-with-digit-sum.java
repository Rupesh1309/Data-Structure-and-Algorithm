class Solution {
    public int minElement(int[] nums) {
        int min=Integer.MAX_VALUE;;
        int[] temp=new int[nums.length];
        for(int i=0; i<nums.length; i++){
            int temp1=0;
            int temp2=nums[i];
            while(temp2!=0){
                temp1 += temp2%10;
                temp2 /= 10;
            }
            temp[i]=temp1;
            min=Math.min(temp[i],min);
        }
        return min;
    }
}