class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int Slarge=-1;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                int num=s.charAt(i)-'0';
                if(num>largest){
                    Slarge=largest;
                    largest=num;
                } else if(num>Slarge && num<largest){
                    Slarge=num;
                }
            }
        }
        return Slarge;
    }
}