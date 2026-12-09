class Solution {
    public List<Integer> pancakeSort(int[] arr) {
        List<Integer> R = new ArrayList<>();
        int n = arr.length;
        for ( int size = n; size > 1; size--)
        {
            int idx = 0;
            for ( int i = 1; i < size; i++)
            {
                if ( arr[i] > arr[idx]) idx = i;
            }
            if ( idx == size - 1) continue;
            if ( idx != 0)
            {
                flip( arr, idx + 1);
                R.add( idx + 1);
            }
            flip(arr, size);
            R.add(size);
        }
        return R; 
    }
    void flip( int[] arr, int k)
    {
        int i = 0, j = k - 1;
        while ( i < j)
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
}