class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        List<int[]> list = new ArrayList<>();
        for(int i = 0; i < n; i++){
            if(lights[i] > 0)
            {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);
                list.add(new int[]{l, r});
            }
        }
        list.sort((a, b) -> a[0] - b[0]);
        int ans = 0, maxReach = -1;
        for(int[] interval : list)
        {
            int l = interval[0], r = interval[1];
            if(l > maxReach + 1)
            {
                int len = l - maxReach - 1;
                ans += (len + 2) / 3;
            }
            maxReach = Math.max(maxReach, r);
        }
        if(maxReach < n - 1)
        {
            int len = n - maxReach - 1;
            ans += (len + 2) / 3;
        }
        return ans;
    }
}