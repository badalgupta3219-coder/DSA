class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeMap<Integer, Integer> bulbFreq = new TreeMap<>() ;
        for(int b : bulbs) {
            bulbFreq.put(b, bulbFreq.getOrDefault(b, 0) + 1) ;
        }
        List<Integer> ans = new ArrayList<>() ;
        for(TreeMap.Entry<Integer, Integer> bf : bulbFreq.entrySet()) {
            if(bf.getValue() % 2 == 1) {
                ans.add(bf.getKey()) ;
            }
        }
        return ans ;
    }
}