class Solution {
    public int countWords(String[] words1, String[] words2) {
        int count=0;
        HashMap<String, Integer> map1=new HashMap<>();
        for(String str1:words1){
            map1.put(str1, map1.getOrDefault(str1,0) + 1);
        }
        HashMap<String, Integer> map2=new HashMap<>();
        for(String str2:words2){
            map2.put(str2, map2.getOrDefault(str2,0) + 1);
        }
        for(String str:map1.keySet()){
            if(map2.containsKey(str)){
                if(map1.get(str).equals(1) && map2.get(str).equals(1)){
                    count++;
                }
            }
        }
        return count;
    }
}