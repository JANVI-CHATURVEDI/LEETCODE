class Solution {
    public int findMaxLength(int[] nums) {
        int n = nums.length;
        int prefixsum = 0;
        int maxl = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0, -1);

        if(n==1) return 0;

        for(int i = 0 ; i < n ; i ++){
            if(nums[i] == 0) prefixsum -= 1;
            else prefixsum += 1;

            if (map.containsKey(prefixsum)) {
                int j = map.get(prefixsum);
                maxl = Math.max(maxl , i - j);
            } else {
                map.put(prefixsum, i);
            }


        }


        return maxl;
    }
}