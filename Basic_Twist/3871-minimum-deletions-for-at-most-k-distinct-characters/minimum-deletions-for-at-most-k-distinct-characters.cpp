class Solution {
public:
    int minDeletion(string s, int k) {
        vector<int> freq(26,0);
        int countDistinct = 0;

        for(char ch : s){
           if(freq[ch - 'a']++ == 0){
                countDistinct++;
           }
        }
        if(countDistinct <= k) return 0;

        int ans = 0;
        int n = freq.size();
        sort(begin(freq),end(freq));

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
};