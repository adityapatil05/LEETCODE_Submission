class Solution {
    public int minimizedStringLength(String s) {
       Map<Character,Integer> n= new HashMap<>();
       int a = s.length();
       for(int i =0; i<a; i++){
        n.put(s.charAt(i),1);
       } 
       return n.size();
    }
}
