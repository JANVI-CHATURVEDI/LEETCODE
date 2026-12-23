class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length() - 1;
        int left = 0;
        int right = 0;
        int max = 0;

        HashMap<Character, Integer> map = new HashMap<>();

        while(right <= n){
            char ch = s.charAt(right);
            if(map.containsKey(ch)){
                while(map.containsKey(ch)){
                    char chl = s.charAt(left);
                    map.remove(chl);
                    left++;
                }
            }
            map.put(ch, map.getOrDefault(ch, 0) + 1);
            max = Math.max(max , right - left + 1);
            right++;
        }

        return max;
    }
}