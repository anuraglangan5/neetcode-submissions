class Solution {
    public String mergeAlternately(String word1, String word2) {
        int i=0,j=0;
        String merged = "";
        while(i<word1.length() && j<word2.length()){
            merged += word1.charAt(i);
            i++;
            merged += word2.charAt(j);
            j++;
        }
        if(i<word1.length()){
            while(i<word1.length()){
                merged += word1.charAt(i);
                i++;
            }
        } else{
            while(j<word2.length()){
                merged += word2.charAt(j);
                j++;
            }
        }
        return merged;
    }
}