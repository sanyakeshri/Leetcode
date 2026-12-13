// 151. Reverse Words in a String:
class Solution {
    public String reverseWords(String s) {

        // Remove starting and ending spaces
        s = s.trim();

        // Split string into words
        String[] words = s.split("\\s+");

        // Create StringBuilder
        StringBuilder result = new StringBuilder();

        // Traverse words in reverse order
        for (int i = words.length - 1; i >= 0; i--) {

            result.append(words[i]);

            // Add space between words
            if (i != 0) {
                result.append(" ");
            }
        }

        return result.toString();
    }
}