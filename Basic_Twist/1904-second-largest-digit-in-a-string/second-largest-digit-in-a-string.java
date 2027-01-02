class Solution {
    public int secondHighest(String s) {
        int max_digit = -1;
        int secondLargest = -1;
        for(char c : s.toCharArray()){
            if(c >= 'a' && c <= 'z') continue;
            int digit = c - '0';
            if(digit > max_digit){
                secondLargest = max_digit;
                max_digit = digit;
            }else if(digit > secondLargest && digit < max_digit){
                secondLargest = digit;
            }
            
        }
        return secondLargest;
    }
}