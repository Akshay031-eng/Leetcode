class Solution {
    public int removeElement(int[] nums, int val) {
        int k =0;

        if(nums.length == 0) return 0;
        for (int num : nums){
            if(num != val){
                nums[k++] = num;
            }
        
        }
        return k;
    }
}