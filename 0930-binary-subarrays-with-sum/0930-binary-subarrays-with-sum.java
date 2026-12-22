class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int n = nums.length-1;
        int sum = 0;
        int count = 0;

        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0, 1);

        for (int num : nums) {
            sum += num;
            int req = sum - goal;
            count += map.getOrDefault(req, 0);
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }


        return count;
    }
}