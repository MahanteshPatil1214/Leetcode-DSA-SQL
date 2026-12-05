class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(); // acts as a stack

        for (char c : s.toCharArray()) {
            if (sb.length() > 0) {
                char top = sb.charAt(sb.length() - 1);
                int diff = Math.abs(top - c);

                // consecutive normally (diff 1) or circularly ('a' and 'z', diff 25)
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(sb.length() - 1); // remove the pair
                    continue;
                }
            }
            sb.append(c);
        }

        return sb.toString();
    }
}