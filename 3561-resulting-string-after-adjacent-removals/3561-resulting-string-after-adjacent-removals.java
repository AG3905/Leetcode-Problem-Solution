
class Solution {
    public String resultingString(String s) {
        Stack<Character> stk = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!stk.isEmpty()) {
                char prev = stk.peek();

                if (Math.abs(prev - ch) == 1 ||
                    Math.abs(prev - ch) == 25) {
                    stk.pop();
                    continue;
                }
            }

            stk.push(ch);
        }

        StringBuilder ans = new StringBuilder();

        for (char ch : stk) {
            ans.append(ch);
        }

        return ans.toString();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna