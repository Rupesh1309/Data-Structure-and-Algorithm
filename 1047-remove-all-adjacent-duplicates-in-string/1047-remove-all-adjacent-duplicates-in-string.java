class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st=new Stack<>();
        Stack<Character> temp=new Stack<>();
        StringBuilder str=new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(i==0) st.push(s.charAt(i));
            else if(!st.isEmpty() && s.charAt(i)==st.peek()){
                st.pop();
            } else {
                st.push(s.charAt(i));
            }
        }
        while(!st.isEmpty()){
            temp.push(st.peek());
            st.pop();
        }
        while(!temp.isEmpty()){
            str.append(temp.peek());
            temp.pop();
        }
        return str.toString();
    }
}