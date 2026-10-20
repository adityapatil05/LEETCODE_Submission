class Solution {
    public int sortableIntegers(int[] nums) {
        
        int n = nums.length;
         int sum = 0;

        for (int k = 1; k <= n; k++) {
            if (n % k != 0) continue;

            if (canSort(nums, k)) {
                sum += k;
            }
        }

        return sum;
    }

    private boolean canSort(int[] nums, int k) {
        int n = nums.length;
        int prevMax = Integer.MIN_VALUE;

        for (int start = 0; start < n; start += k) {
            int end = start + k;

            int drops = 0;
            int min = nums[start];
            int max = nums[start];

            for (int i = start; i < end; i++) {
                min = Math.min(min, nums[i]);
                max = Math.max(max, nums[i]);

                if (i > start && nums[i] < nums[i - 1]) {
                    drops++;
                }
            }

            if (drops > 1) return false;

            if (drops == 1 && nums[end - 1] > nums[start]) {
                return false;
            }

            if (min < prevMax) return false;

            prevMax = max;
        }

        return true;
    }

}
