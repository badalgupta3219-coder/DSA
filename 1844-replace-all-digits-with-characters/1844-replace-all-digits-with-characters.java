class Solution {
    public String replaceDigits(String s) {
        String result = "";
        int n = s.length();
        for ( int i = 0; i < n; i++)
        {
            if ( i % 2 == 1)
            {
                char shift = (char) ( s.charAt(i - 1) + (s.charAt(i) - '0'));
                result += shift;
            }
            else
            {
                result += s.charAt(i);
            }
        }
        return result;
    }
}