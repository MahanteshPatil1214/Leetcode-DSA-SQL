class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder current = new StringBuilder();
        
        for (String word : words) {
            current.append(word);
            
            // Check if we have formed the exact target string
            if (current.length() == s.length()) {
                return current.toString().equals(s);
            }
            
            // Early exit if the built string exceeds the target length
            if (current.length() > s.length()) {
                return false;
            }
        }
        
        return false;
    }
}
