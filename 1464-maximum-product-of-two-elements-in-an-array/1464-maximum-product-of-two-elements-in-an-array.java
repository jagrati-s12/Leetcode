class Solution {
    public int maxProduct(int[] nums) {
        int i = 0 ;
        int ans = 0;

        while(i<nums.length){
            int j = i+1;
            while(j<nums.length){
            ans = Math.max((nums[i] - 1) * (nums[j] - 1),ans);
            j++;
            }
            i++;
        }
        return ans;
    }
}