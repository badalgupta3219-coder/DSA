import java.math.BigInteger;
class Solution {
    private static final long MOD = 1000000007L;
    private boolean me ( int x, int n)
    {
        double lhs = ( n - x - 1) * Math.log1p(1.0/x);
        double rhs = Math.log(x);
        if ( Math.abs(lhs - rhs) > 1e-11) return lhs > rhs;
        return BigInteger.valueOf(x+1).pow(n-x-1).compareTo(BigInteger.valueOf(x).pow(n - x)) > 0;
    }
    private long you ( long base, long exp)
    {
        long ans = 1;
        base %= MOD;
        while ( exp > 0)
        {
            if ((exp & 1L) == 1L){
                ans = (ans * base) % MOD;
            }
            base = (base * base) % MOD;
            exp >>= 1;
        }
        return ans;
    }
    public int maximumPowerValue(int n) {
        int x = 1;
        while ( x < n && me(x, n)) x++;
        return (int) you(x, n - x);
    }
}