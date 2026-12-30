class Solution {
    public String kthDistinct(String[] arr, int k) {
         Map<String , Integer>map = new HashMap<>();

        for(String str : arr){
            map.put(str , map.getOrDefault(str , 0) + 1);
        }
        for(int i = 0; i < arr.length && k > 0; i++){
            String str = arr[i];
            if(map.get(str) == 1){
                k--;
            } 
            if(k == 0){
                return str;
            }   
        }
        return "";
    }
}