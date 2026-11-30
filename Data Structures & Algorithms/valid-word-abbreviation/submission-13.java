class Solution {
    public boolean validWordAbbreviation(String word, String abbr) {
        boolean flag = false;
        String dig = "";
        int i=0;
        int j=0;
        int m=word.length();
        int n=abbr.length();
        while(i<m && j<n){
            if(Character.isDigit(abbr.charAt(j))){
                if(flag == false && abbr.charAt(j)=='0'){
                    return false;
                }
                flag = true;
                dig += abbr.charAt(j);
                j++;
            }else if(flag == true){
                flag = false;
                i += Integer.parseInt(dig);
                dig = "";
                if(i>=m){
                    return false;
                }
            }else{
                if(word.charAt(i) == abbr.charAt(j)){
                    i++;
                    j++;
                } else{
                    return false;
                }   
            }
            if(flag == true && j>=n){
                flag = false;
                i += Integer.parseInt(dig)-1;
                if(i>=m){
                    return false;
                }
            }
        }
        return true;
    }
}