class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> st=new Stack<>();
        Stack<Character> st2=new Stack<>();
        StringBuilder str=new StringBuilder();
        StringBuilder str2=new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)!='#'){
                st.push(s.charAt(i));
            } else if(s.charAt(i)=='#' && !st.isEmpty()){
                st.pop();
            }
        }
        for(int i=0; i<t.length(); i++){
            if(t.charAt(i)!='#'){
                st2.push(t.charAt(i));
            } else if(t.charAt(i)=='#' && !st2.isEmpty()){
                st2.pop();
            }
        }
        while(!st.isEmpty()){
            str.append(st.peek());
            st.pop();
        }
        while(!st2.isEmpty()){
            str2.append(st2.peek());
            st2.pop();
        }
        if(str.toString().equals(str2.toString())) return true;
        return false;
    }
}