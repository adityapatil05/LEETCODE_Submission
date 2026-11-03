class Solution {
    public int minMoves(int[] nums) {
       int min=Integer.MIN_VALUE;
       for(int x:nums){
        min=Math.max(min,x);
       }
       int result=0;
       for(int a: nums){
        result+=(min-a);
       } 
       return result;
    }
}
