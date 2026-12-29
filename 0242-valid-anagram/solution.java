class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;

        int[] fix= new int[26];
        for(int i=0;i<s.length();i++){
            fix[s.charAt(i)-'a']++;
            fix[t.charAt(i)-'a']--;
        }
        for(int c: fix){
            if(c!=0) return false;
        }
        return true;
    }
}
