class Solution {
    public int smallestValue(int n) 
    {
        int num = primeFactors(n);
        if(num == n)
        {
            return n;
        }
        return smallestValue(num);
    }
    int primeFactors(int n) 
    {
        int ans = 0;
        for(int i = 2; i <= n / i; i++)
        {
            while(n % i == 0){
                ans += i;
                n /= i;
            }
        }
        if(n > 1)
        {
            ans += n;
        }
        return ans;
    }
}