class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        long result = 0L;
        int n = nums.length;

        result = Math.max(result,Math.abs((long)nums[0]*nums[1]));
        result = Math.max(result,Math.abs((long)nums[n-1]*nums[n-2]));
        result = Math.max(result,Math.abs((long)nums[0]*nums[n-1]));

        return result*100000;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna