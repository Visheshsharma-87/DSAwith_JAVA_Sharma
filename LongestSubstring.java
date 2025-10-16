import java.util.HashSet;

public class LongestSubstring {
    public static void main(String[] args) {
        String str = "abcabcbb";
        int maxLength = 0, i = 0, j = 0;
        HashSet<Character> set = new HashSet<>();

        while (j < str.length()) {
            if (!set.contains(str.charAt(j))) {
                set.add(str.charAt(j));
                maxLength = Math.max(maxLength, j - i + 1);
                j++;
            } else {
                set.remove(str.charAt(i));
                i++;
            }
        }

        System.out.println("Length of Longest Substring: " + maxLength);
    }
}
