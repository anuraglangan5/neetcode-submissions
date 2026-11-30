class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        Map<Character, Integer> s1 = new HashMap<>();
        Map<Character, Integer> t1 = new HashMap<>();
        for(int i=0;i<s.length();i++) {
            if(s1.containsKey(s.charAt(i))) {
                s1.put(s.charAt(i), s1.get(s.charAt(i)) + 1 );
            }else {
                s1.put(s.charAt(i), 1);
            }
            
            if(t1.containsKey(t.charAt(i))) {
                t1.put(t.charAt(i), t1.get(t.charAt(i)) + 1 );
            }else {
                t1.put(t.charAt(i), 1);
            }
        }

        if(s1.equals(t1)) {
            return true;
        } else {
            return false;
        }
    }
}
