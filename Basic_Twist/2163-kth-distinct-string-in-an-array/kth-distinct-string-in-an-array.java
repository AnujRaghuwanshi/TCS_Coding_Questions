class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> mpp = new LinkedHashMap<>();
        for(String str : arr){
            mpp.put(str,mpp.getOrDefault(str,0)+1);
        }
        int count = 1;
        for(Map.Entry<String,Integer> entry : mpp.entrySet()){
            if(entry.getValue() == 1 && count++ == k) return entry.getKey();
        }
        return "";
    }
}