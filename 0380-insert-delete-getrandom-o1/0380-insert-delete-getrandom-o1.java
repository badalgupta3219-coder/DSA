class RandomizedSet {
    int[] arr = new int[16];
    int size = 0;
    HashMap<Integer, Integer> p = new HashMap<>();
    Random r = new Random();
    public RandomizedSet() {
        
    }
    
    public boolean insert(int val) {
        if ( p.containsKey(val)) return false;
        if ( size == arr.length) arr = java.util.Arrays.copyOf(arr, size*2);
        arr[size] = val;
        p.put(val, size);
        size++;
        return true;
    }
    
    public boolean remove(int val) {
        Integer idx = p.get(val);
        if ( idx == null) return false;
        int last = arr[size - 1];
        arr[idx] = last;
        p.put(last, idx);
        size--;
        p.remove(val);
        return true;
    }
    
    public int getRandom() {
        return arr[r.nextInt(size)];
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */