class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder("");
        for(int i = 0; i < n; i++) 
        {
            if(i % 2 != 0) 
            {
                char c = s.charAt( i - 1);
                int x = s.charAt(i)-'0';
                char nc = (char)(c + x);
                sb.append(nc);
            }
            else
            {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}