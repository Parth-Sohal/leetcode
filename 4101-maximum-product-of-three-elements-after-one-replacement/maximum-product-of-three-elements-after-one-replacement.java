class Solution {
    public long maxProduct(int[] nums) {
        
        Arrays.sort(nums);

        long prod =  100000 ; 
        int n = nums.length ; 

        long a = prod * Math.abs(nums[n-1]) * Math.abs(nums[n-2]);
        long b = prod * Math.abs(nums[0]) * Math.abs(nums[n-1]);
        long c = prod * Math.abs(nums[0]) * Math.abs(nums[1]);

        return Math.max(a , Math.max(b,c)); 
    }
}