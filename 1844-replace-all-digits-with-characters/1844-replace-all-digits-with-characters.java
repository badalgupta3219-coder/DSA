class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(n);
        for ( int i = 0; i < n; i++)
        {
            if ( i % 2 == 1)
            {
                int t = Character.getNumericValue(s.charAt(i));
                sb.append((char) ( s.charAt(i - 1) + t));
            }
            else
            {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}