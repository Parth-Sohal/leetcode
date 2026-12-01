class Solution {

    private boolean ugly(int n){


        if(n == 1)return true ; 


        if(n % 2 == 0){
            return ugly(n/2) ;
        }

        if(n % 3 == 0){
            return ugly(n/3) ;
        }

        if(n % 5 == 0){
            return ugly(n/5) ;
        }


        return false ; 

        
        
    }
    
    public boolean isUgly(int n) {
        if(n <= 0)return false; 
        return ugly(n);
    }
}

// 15 15 / 5 = 3 / 3 = 1 