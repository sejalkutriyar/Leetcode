class Solution {
    public String reverseStr(String s, int k) {
        char[] ch= s.toCharArray(); 
        for(int i = 0; i < ch.length; i += k*2){
            int left = i;
            int right = i + k - 1;
            if(right >= ch.length) {
                right = ch.length-1;
            }
            while(left < right) {
                char temp = ch[left];
                ch[left] = ch[right];
                ch[right] = temp;
                left++;
                right--;
            }
        }
        return new String(ch);
    }
}