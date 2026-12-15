class LFUCache {
    int cap, size, minFreq;
    int[] val = new int[100_001];
    int[] freq = new int[100_001];                     
    int[] prev = new int[100_001];
    int[] next = new int[100_001];
    int[] head = new int[200_005];        
    int[] tail = new int[200_005];                

    public LFUCache(int capacity) {
        cap = capacity;
        for (int i = 0; i < head.length; i++) 
        {
            head[i] = -1;
            tail[i] = -1;
        }
    }
      void addFront(int f, int key) 
      {
        prev[key] = -1;
        next[key] = head[f];
        if (head[f] != -1) prev[head[f]] = key;
        else tail[f] = key;                            
        head[f] = key;
    }
    void unlink(int f, int key) 
    {
        int p = prev[key], n = next[key];
        if (p != -1) next[p] = n;
        else head[f] = n;                              
        if (n != -1) prev[n] = p;
        else tail[f] = p;                              
    }
    void touch(int key) 
    {
        int f = freq[key];
        unlink(f, key);
        if (head[f] == -1 && minFreq == f) minFreq = f + 1;
        freq[key] = f + 1;
        addFront(f + 1, key);
    }
    
    public int get(int key) {
        if (freq[key] == 0) return -1;
        touch(key);
        return val[key];
    }
    
    public void put(int key, int value) {
         if (freq[key] != 0) 
         {
            val[key] = value;
            touch(key);
            return;
         }
        if (size == cap) 
        {
            int victim = tail[minFreq];                
            unlink(minFreq, victim);
            freq[victim] = 0;
            size--;
        }
        val[key] = value;
        freq[key] = 1;
        addFront(1, key);
        minFreq = 1;
        size++;
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */