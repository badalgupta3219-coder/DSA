class Solution {
    public boolean isPrefixString(String s, String[] words) {
         var sb = new StringBuilder();
        for(var word : words)
        {
            sb.append(word);
            if(sb.toString().equals(s))
            {
                return true;
            }
        }
        return false;
    }
}