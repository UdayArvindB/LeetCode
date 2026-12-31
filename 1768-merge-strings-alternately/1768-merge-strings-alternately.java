class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder(word1.length()+word2.length());
        int left=0, right=0;
        while(left < word1.length() || right < word2.length()){
            if(left < word1.length()){
                sb.append(word1.charAt(left));
                left++;
            }
            if(right < word2.length()){
                sb.append(word2.charAt(right));
                right++;
            }
        }
        return sb.toString();
    }
}