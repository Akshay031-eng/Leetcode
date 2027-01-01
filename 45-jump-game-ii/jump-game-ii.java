class Solution {
    public int jump(int[] nums) {
        if (nums.length <= 1) return 0;

        int totalJump = 0;
        int destination = nums.length - 1;
        int cover = 0;
        int lastJump = 0;

        for (int i = 0; i < nums.length; i++) {
            cover = Math.max(cover, i + nums[i]);
            if (i == lastJump) {
                lastJump = cover;
                totalJump++;

                if (cover >= destination) {
                    return totalJump;
                }
            }
        }
        return totalJump;
    }
}