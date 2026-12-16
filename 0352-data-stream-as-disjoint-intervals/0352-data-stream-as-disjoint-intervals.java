class SummaryRanges {
    TreeMap<Integer, Integer> map = new TreeMap<>();
    public SummaryRanges() {
        
    }
    
    public void addNum(int value) {
        Map.Entry<Integer, Integer> lo = map.floorEntry(value);
        Map.Entry<Integer, Integer> hi = map.higherEntry(value);
        if (lo != null && lo.getValue() >= value) return;
        boolean joinLeft = lo != null && lo.getValue() + 1 == value;
        boolean joinRight = hi != null && hi.getKey() == value + 1;
         if (joinLeft && joinRight) {                                    
            map.put(lo.getKey(), hi.getValue());
            map.remove(hi.getKey());
        } else if (joinLeft) {
            map.put(lo.getKey(), value);                            
        } else if (joinRight) {
            map.remove(hi.getKey());                        
            map.put(value, hi.getValue());
        } else {
            map.put(value, value);                                    
        }
    }

    
    
    public int[][] getIntervals() {
        int[][] res = new int[map.size()][2];
        int i = 0;
        for (java.util.Map.Entry<Integer, Integer> e : map.entrySet()) {
            res[i][0] = e.getKey();
            res[i][1] = e.getValue();
            i++;
        }
        return res;
    }
}

/**
 * Your SummaryRanges object will be instantiated and called as such:
 * SummaryRanges obj = new SummaryRanges();
 * obj.addNum(value);
 * int[][] param_2 = obj.getIntervals();
 */