class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[256];
        int countDistinct = 0;

        for(char ch : s.toCharArray()){
           if(freq[ch - 'a']++ == 0){
                countDistinct++;
           }
        }
        if(countDistinct <= k) return 0;

        int ans = 0;
        Arrays.sort(freq);
        int n = freq.length;

        for(int x : freq){
            if(x == 0) continue;
            if(countDistinct == k) break;
            else{
                ans += x;
                countDistinct--;
            }
        }

        return ans;

    }
}