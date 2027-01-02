class Solution {
    public int scoresSum(int[] nums) {
        int sum = 0;
        for ( int num : nums)
            {
                for ( int i = 1; i <= 9; i++)
                {
                    int temp = num;
                    int count = 0;
                    while ( temp > 0)
                    {
                        if ( temp % 10 == i)
                        {
                            count++;
                        }
                        temp /= 10;
                    }
                    if ( count >= 2) sum += i * count;
                }
            }
        return sum;
    }
}