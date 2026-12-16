class Solution {
    public int firstMissingPositive(int[] nums) {
        int res = 1;
        HashSet<Integer> count = new HashSet<>();
        for(int num : nums) {
            count.add(num);
        }
        while(count.contains(res)){
            res = res+1;
        }
        
        return res;
    }
}