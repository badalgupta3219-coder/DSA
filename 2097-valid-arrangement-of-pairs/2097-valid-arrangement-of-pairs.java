class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int x = pairs.length;
        HashMap< Integer, Integer> map = new HashMap<>();
        int[] val = new int[ 2 * x];
        int[] from = new int[x];
        int[] to = new int[x];
        int count = 0;
        for ( int i = 0; i < x; i++)
        {
            for ( int j = 0; j < 2; j++)
            {
                int v = pairs[i][j];
                Integer got = map.get(v);
                if ( got == null)
                {
                    got = count;
                    map.put( v, count);
                    val[count++] = v;
                }
                if ( j == 0) from[i] = got;
                else to[i] = got;
            }
        }
        int[] head = new int[count];
        for ( int i = 0; i < count; i++) head[i] = -1;
        int[] next = new int[x];
        int[] diff = new int[count];
        for ( int i = 0; i < x; i++)
        {
            next[i] = head[from[i]];
            head[from[i]] = i;
            diff[from[i]]++;
            diff[to[i]]--;
        }
        int start = from[0];
        for ( int i = 0; i < count; i++)
        {
            if ( diff[i] == 1)
            {
                start = i;
                break;
            }
        }
        int[] stack = new int[x + 1];
        int top = 0;
        int[] path = new int[ x + 1];
        int k = x;
        stack[top++] = start;
        while( top > 0)
        {
            int u = stack[top - 1];
            if ( head[u] != -1)
            {
                int e = head[u];
                head[u] = next[e];
                stack[top++] = to[e];
            }
            else
            {
                path[k--] = u;
                top--;
            }
        }
        int[][] result = new int[x][2];
        for ( int i = 0; i < x; i++)
        {
            result[i][0] = val[path[i]];
            result[i][1] = val[path[i + 1]];
        }
        return result;
    }
}