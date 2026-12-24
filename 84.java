// 49. Group Anagrams:

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (String word : strs) {

            // Convert word into character array
            char[] chars = word.toCharArray();

            // Sort characters
            Arrays.sort(chars);

            // Create sorted key
            String key = new String(chars);

            // Create list if key is not present
            map.putIfAbsent(key, new ArrayList<>());

            // Add original word
            map.get(key).add(word);
        }

        return new ArrayList<>(map.values());
    }
}