class Solution {
    public long maxAlternatingSum(int[] nums) {
        int n=nums.length;
        long[] sq=new long[n];        
        long sum=0;
        
        for(int i=0;i<n;i++){
           long y=nums[i];
            sq[i]= y*y;
        }
        Arrays.sort(sq);
        for(int i=0;i<n;i++){

        
    if(i<n/2){
        sum-= sq[i];

    }   else{
        sum+=sq[i];
    } 
        }
    return sum;
    }
}
