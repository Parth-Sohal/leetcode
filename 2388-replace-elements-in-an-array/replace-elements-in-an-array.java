class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {


        HashMap<Integer , Integer > map = new HashMap<>() ;
        int n = nums.length , m = operations.length ; 

        for(int i = 0 ; i < n ; i++){
            map.put(nums[i] , i) ;
        }


        for(int i = 0 ; i < m ; i++){

            int a = operations[i][0] ;
            int b = operations[i][1] ;

            int idx = map.get(a);

            map.remove(a); 

            nums[idx] = b ;

            map.put(b , idx) ;
            
        }

        
        return nums ; 
        
        
        
    }
}