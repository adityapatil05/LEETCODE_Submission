class Solution {
    public int majorityElement(int[] nums) {
        int count=0;
        
        int j=0;
        Arrays.sort(nums);
        int n=nums.length;
        return nums[n/2];

    }
}
