class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        
        for(int i=0 ; i<nums.length ; i++) map.put(nums[i],i);

        for(int[] op : operations){
            nums[map.get(op[0])] = op[1];
            map.put(op[1],map.get(op[0]));
        }

        return nums;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna