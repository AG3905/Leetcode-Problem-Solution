class Solution {
    public long maxProduct(int[] nums) {
        // Arrays.sort(nums);

        long result = 0L;
        int n = nums.length;

        // result = Math.max(result,Math.abs((long)nums[0]*nums[1]));
        // result = Math.max(result,Math.abs((long)nums[n-1]*nums[n-2]));
        // result = Math.max(result,Math.abs((long)nums[0]*nums[n-1]));

        long num1 = 0l;
        long num2 = 02;

        for(int i : nums){
            i = Math.abs(i);
            if(i>num1){
                num2=num1;
                num1=i;
            }else if(i>num2){
                num2=i;
            }
        }

        return num1*num2*100000;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna