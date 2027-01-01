class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i, 0)+1);
        }
        ArrayList<Integer> ans=new ArrayList<>();
        for(int ele=1; ele<=n; ele++){
            if(map.get(ele)==null){
                ans.add(ele);
            }
        }
        return ans;
    }
}