
class Solution {
    public int strStr(String haystack, String needle) {

        for (int i = 0; i <= haystack.length() - needle.length(); i++) {

            if (haystack.substring(i, i + needle.length()).equals(needle)) {
                return i;
            }
        }

        return -1;
    }
}

public class FindIndex {
    public static void main(String[] args) {

        String haystack = "sadbutsad";
        String needle = "sad";

        Solution obj = new Solution();

        int result = obj.strStr(haystack, needle);

        System.out.println("First occurrence index: " + result);
    }
}
