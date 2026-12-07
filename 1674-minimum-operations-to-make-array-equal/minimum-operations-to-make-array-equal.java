class Solution {
    public int minOperations(int n) {

        int middle = n ; 
        

        int count = 0 ; 

        int low = 1 ; 
        int high = (2 * (n - 1)) + 1 ; 


        while( low < high ){

            count += (middle - low) ;
            low += 2 ; 
            high -= 2 ; 
            
        }

        return count ; 
           
        
        
    }
}