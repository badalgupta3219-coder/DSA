class Solution {
    public int percentageLetter(String s, char letter) {
        int removed = s.length() - s.replace(String.valueOf(letter), "").length();
        return removed * 100 / s.length();
    }
}