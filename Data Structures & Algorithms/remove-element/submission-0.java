class Solution {
    public int removeElement(int[] nums, int val) {
        int i=0, k=0;
        int[] ans = new int[nums.length];
        for(i=0;i<nums.length;i++) {
            if(nums[i]!=val){
                ans[k]=nums[i];
                k++;
            }
        }
        for(i=0; i<k;i++){
            nums[i] = ans[i];
        }
        return k;
    }
}