class Solution {
    public long[] maximumSum(int[] nums, int[][] queries) {
        int n = nums.length;
        long[][] t = new long[2 * n][8];
        for ( int i = 0; i < n; i++)
        {
            long b = -((long) nums[i]);
            long[] leaf = t[n + i];
            leaf[0] = b;
            long pos = Math.max(0L,b);
            Arrays.fill(leaf, 1, 8, pos);
        }
        for ( int i = n - 1; i >= 1; i--)
        {
            merge(t[i << 1], t[(i << 1) | 1], t[i]);
        }
        long[] lc = new long[8];
        long[] rc = new long[8];
        long[] ans = new long[queries.length];
        for ( int q = 0; q < queries.length; q++)
        {
            int r = queries[q][1] + n;
            int l = queries[q][0] + n;
            Arrays.fill(lc, 0);
            Arrays.fill(rc, 0);
            while ( l <= r)
            {
                if ((l & 1) == 1)
                {
                    merge(lc,t[l++], lc);
                }
                if ((r & 1) == 0)
                {
                    merge(t[r--], rc, rc);
                }
                l >>= 1;
                r >>= 1;
            }
            long sum1 = lc[0] + rc[0];
            long best2 = max5(
                lc[7],rc[7],lc[3]+rc[3],lc[6]+rc[1],lc[2]+rc[5]
            );
            ans[q] = 2 * best2 - sum1;
        }
        return ans;
    }
    private void merge(long[] a , long[] b, long[] out)
    {
        long as = a[0],aP1=a[1],aS1=a[2],aB1=a[3],aPS=a[4],aP2=a[5],aS2=a[6],aB2=a[7];
        long bs = b[0],bP1=b[1],bS1=b[2],bB1=b[3],bPS=b[4],bP2=b[5],bS2=b[6],bB2=b[7];
        out[0] = as + bs;
        out[1] = Math.max(aP1,as+bP1);
        out[2] = Math.max(bS1,aS1+bs);
        out[3] = max3(aB1,bB1,aS1+bP1);
        out[4] = max3(as+bPS,aPS+bs,aP1+bS1);
        out[5] = max4(aP2,aP1+bB1,aPS+bP1,as+bP2);
        out[6] = max4(bS2,aB1+bS1,aS1+bPS,aS2+bs);
        out[7] = max5(aB2,bB2,aB1+bB1,aS2+bP1,aS1+bP2);
    }
    private long max3(long a, long b, long c)
    {
        return Math.max(a, Math.max(b,c));
    }
    private long max4(long a, long b, long c, long d)
    {
        return Math.max(Math.max(a,b),Math.max(c,d));
    }
    private long max5(long a, long b, long c, long d, long e)
    {
        return Math.max(max4(a,b,c,d),e);
    }
}