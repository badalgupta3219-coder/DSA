class Solution {
    public int minimumBuckets(String h) {
        int n = h.length();
        int ans = 0;
        char[] arr = h.toCharArray();
        for(int i = 0; i < n; i++) 
        {
            if(arr[i] == 'H') 
            {
                if(i > 0 && arr[i - 1] == 'B') 
                {
                    continue;
                }
                if(i + 1 < n && arr[i + 1] == '.') 
                {
                    arr[i + 1] = 'B';
                    ans++;
                }
                else if(i > 0 && arr[i - 1] == '.') 
                {
                    arr[i - 1] = 'B';
                    ans++;
                }
                else
                {
                    return -1;
                }
            }
        }
        return ans;
    }
}