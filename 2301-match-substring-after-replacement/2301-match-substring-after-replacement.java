class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length(), m = sub.length();
        boolean[][] map = new boolean[128][128];
        for (char[] ch : mappings) 
        {
            map[ch[0]][ch[1]] = true;
        }
        for (int i = 0; i <= n - m; i++) 
        {
            int j = 0;
            while (j < m) 
            {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);
                if (a != b && !map[a][b]) 
                {
                    break;
                }
                j++;
            }
            if (j == m) return true;
        }
        return false;
    }
}