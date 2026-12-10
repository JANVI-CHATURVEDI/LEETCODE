class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int l = 0;
        int r = 0;
        int max = 0 ;
        HashSet<Character> set = new HashSet<>();

        while(r < n){
            char ch = s.charAt(r);
            
            while(set.contains(ch)){
                set.remove(s.charAt(l));
                l++;
            }

            max = Math.max(max , r-l+1);

            set.add(ch);
            r++;
        }

        return max;
    }
}