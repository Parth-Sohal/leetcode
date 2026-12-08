class Solution {
    public int waysToSplitArray(int[] nums) {

        int n = nums.length ; 
        long total = 0 ; 

        for(int i : nums){
            total += i ; 
        }

        long currSum = 0 ; 

        int count = 0 ; 


        for(int i = 0 ; i < n - 1  ; i++){
            currSum += nums[i];
            total -= nums[i];

            if(currSum >= total)count++;
        }

        return count ; 


    }
}