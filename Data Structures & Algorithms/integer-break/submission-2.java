class Solution {
    public int integerBreak(int n) {
        if (n == 2) {
            return 1;
        }
        if (n == 3) {
            return 2;
        }
        if (n % 3 == 0) {
            int count = n / 3;
            int res = 1;
            for (int k = 0; k < count; k++) {
                res *= 3;
            }
            return res; 
        }
        if (n % 3 == 1) {
            int count = n / 3;
            int res = 1;
            for (int k = 0; k < count - 1; k++) {
                res *= 3;
            } 
            return res * 4; 
        }
        
            int count = n / 3;
            int res = 1;
            for (int k = 0; k < count; k++) {
                res *= 3;
            } 
            return res * 2;  
        
    }
}