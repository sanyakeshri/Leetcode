// 409. Longest Palindrome:

class Solution {
    public int longestPalindrome(String s) {

        int[] freq = new int[128];

        // Step 1: Count frequency
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }

        int length = 0;
        boolean hasOdd = false;

        // Step 2: Calculate palindrome length
        for (int count : freq) {

            length += (count / 2) * 2;

            if (count % 2 == 1) {
                hasOdd = true;
            }
        }

        // Step 3: Add one middle character
        if (hasOdd) {
            length++;
        }

        return length;
    }
}