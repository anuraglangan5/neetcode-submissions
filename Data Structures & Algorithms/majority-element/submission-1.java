class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> ans = new HashMap<Integer, Integer>();
        int maj=0, maj_occ = 0;
        for(int i=0;i<nums.length;i++){
            if(ans.containsKey(nums[i])){
                ans.put(nums[i], ans.get(nums[i]) + 1);
                if(ans.get(nums[i])>maj_occ){
                    maj = nums[i];
                    maj_occ = ans.get(nums[i]);
                }
            } else {
                ans.put(nums[i],1);
                if(ans.get(nums[i])>maj_occ){
                    maj = nums[i];
                    maj_occ = ans.get(nums[i]);
                }
            }
        }
        return maj;
    }
}