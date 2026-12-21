class Solution {
    public String minWindow(String s, String t) {
        int n = s.length();
        int left = 0;
        int right = 0;
        HashMap<Character, Integer> needMap = new HashMap<>();
        HashMap<Character, Integer> windowMap = new HashMap<>();
        int formed = 0;

        int minLength = Integer.MAX_VALUE;
        int startIndex = 0;

        for (char ch : t.toCharArray()) {
            needMap.put(ch, needMap.getOrDefault(ch, 0) + 1);
        }
        int required = needMap.size();

        while (right < n) {
            char ch = s.charAt(right);
            if (needMap.containsKey(ch)) {
                windowMap.put(ch, windowMap.getOrDefault(ch, 0) + 1);
                if (windowMap.get(ch).intValue() == needMap.get(ch).intValue()) {
                    formed++;
                }
            }

            while (formed == required) {

                if (right - left + 1 < minLength) {
                    minLength = right - left + 1;
                    startIndex = left;
                }
                char leftChar = s.charAt(left);

                if (needMap.containsKey(leftChar)) {
                    windowMap.put(leftChar, windowMap.get(leftChar) - 1);

                    if (windowMap.get(leftChar) < needMap.get(leftChar)) {
                        formed--;
                    }
                }

                left++;
            }

            right++;

        }

        return minLength == Integer.MAX_VALUE
                ? ""
                : s.substring(startIndex, startIndex + minLength);

    }
}