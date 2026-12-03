class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        go ( candidates , 0, target, new ArrayList<>(), res);
        return res;
    }
    void go ( int[] candidates, int start, int remaining, List<Integer> path, List<List<Integer>> res)
    {
        if ( remaining == 0)
        {
            res.add( new ArrayList<>(path));
            return;
        }
        if ( remaining < 0) return;
        for ( int i = start; i < candidates.length; i++)
        {
            path.add(candidates[i]);
            go(candidates, i, remaining - candidates[i], path, res); 
             path.remove(path.size() - 1);  
        }
    }
}