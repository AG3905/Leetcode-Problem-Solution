class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        
        for(int i=0 ; i<s.length();i++){
            if(i%2!=0){
                int a = s.charAt(i-1)+(s.charAt(i)-'0');
                sb.append((char)a);
            }else{
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna