class StreamChecker {
    class Node {
        Node[] k = new Node[26];
        boolean end;
    }
    Node root = new Node();
    int maxLen = 0;
    StringBuilder sb = new StringBuilder();
    public StreamChecker(String[] words) {
        for ( String w : words)
        {
            maxLen = Math.max( maxLen, w.length());
            Node cur = root;
            for ( int i = w.length() - 1; i >= 0; i--)
            {
                int c = w.charAt(i) - 'a';
                if ( cur.k[c] == null) cur.k[c] = new Node();
                cur = cur.k[c];
            }
            cur.end = true;
        }
    }
    
    public boolean query(char letter) {
        sb.append(letter);
        Node cur = root;
        for ( int i = sb.length() - 1, steps = 0; i >= 0 && steps < maxLen; i--, steps++)
        {
            cur = cur.k[sb.charAt(i) - 'a'];
            if ( cur == null) return false;
            if ( cur.end) return true;
        }
        return false;
    }
}

/**
 * Your StreamChecker object will be instantiated and called as such:
 * StreamChecker obj = new StreamChecker(words);
 * boolean param_1 = obj.query(letter);
 */