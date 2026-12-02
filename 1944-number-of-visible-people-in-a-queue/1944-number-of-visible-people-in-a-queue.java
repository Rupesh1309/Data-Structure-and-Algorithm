class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        int[] answer=new int[heights.length];
        Stack<Integer> st=new Stack<>();
        for(int i=heights.length-1; i>=0; i--){
            int count=0;
            if(i==heights.length-1){
                answer[i]=count;
                st.push(heights[i]);
            }
            else if(!st.isEmpty() && st.peek()<heights[i]){
                while(!st.isEmpty() && st.peek()<heights[i]){
                    count++;
                    st.pop();
                }
                if(!st.isEmpty() && st.peek()>heights[i]){
                    count++;
                    answer[i]=count;
                } else {
                    answer[i]=count;
                }
                st.push(heights[i]);
            } else if(!st.isEmpty() && st.peek()>heights[i]){
                count++;
                answer[i]=count;
                st.push(heights[i]);
            }
        }
        return answer;
    }
}