class Solution {
    public boolean isHappy(int n) {
        while(n != 1 && n != 4) {
            int temp = 0;
            while(n>0) {
                int k = n%10;
                n = n/10;
                temp += k*k;
            }
            n = temp;
        }
        return n == 1;
    }
}