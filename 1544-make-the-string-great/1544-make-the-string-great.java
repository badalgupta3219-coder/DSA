class Solution {
    public String makeGood(String s) {
        StringBuilder sb = new StringBuilder();

        int i = 0, j = -1;

        while (i < s.length()) {
            if (j >= 0 && Math.abs(sb.charAt(j) - s.charAt(i)) == 32) {
                sb.deleteCharAt(j);
                j--;
            } else {
                sb.append(s.charAt(i));
                j++;
            }

            i++;
        }

        return sb.toString();
    }
}