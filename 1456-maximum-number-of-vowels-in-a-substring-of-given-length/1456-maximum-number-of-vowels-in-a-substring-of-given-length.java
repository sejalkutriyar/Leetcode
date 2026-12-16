class Solution {
    public int maxVowels(String s, int k) {
        int count = 0;
        int max = 0;
        int left = 0;
        for(int right = 0; right < s.length(); right++) {
            if(isVowel(s.charAt(right))) {
                count++;
            }
            if(right - left + 1 == k) {
                max = Math.max(max, count);
                if(isVowel(s.charAt(left))) {
                    count--;
                }
                left++;
            }
        }
        return max;
    }
    public boolean isVowel(char ch) {
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
}