class Solution {
    public boolean checkString(String s) {
        boolean isB = false;
        
        for(char c : s.toCharArray()){
            if(c=='b') isB = true;
            else if(isB && c=='a') return false;
        }

        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna