class Solution {
    public int divide(int dividend, int divisor) {
        //your code goes here
       if (dividend == divisor) return 1;
if (dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE;

boolean sign = true;
if (divisor < 0 && dividend >= 0) sign = false;
if (dividend < 0 && divisor > 0) sign = false;

long n = Math.abs((long) dividend);
long d = Math.abs((long) divisor);
long ans = 0;

while (n >= d) {
    int cnt = 0;
    while (n >= (d << (cnt + 1))) {
        cnt++;
    }
    ans += (1L << cnt);
    n = n - (d << cnt);
}

if (ans >= (1L << 31) && sign) return Integer.MAX_VALUE;
if (ans >= (1L << 31) && !sign) return Integer.MIN_VALUE;

return sign ? (int) ans : (int) -ans;
    }
}