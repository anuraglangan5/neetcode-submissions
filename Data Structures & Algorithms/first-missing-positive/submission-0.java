class Solution {
    public int firstMissingPositive(int[] nums) {
        int res = 1;
        HashSet<Integer> count = new HashSet<>();
        for(int num : nums) {
            count.add(num);
            if(num==res){
                res = res+1;
                while(count.contains(res)){
                    res = res+1;
                }
            }
        }
        return res;
    }
}