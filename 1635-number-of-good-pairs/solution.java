class Solution {
    public int numIdenticalPairs(int[] nums) {
          int count[]=new int [111];
        int ans=0;
        for(int a: nums){
            ans+=count[a]++;
        }
        return ans;
        
    }
}
