class Cashier{

    int n ;
    int discount ; 
    HashMap<Integer , Integer > priceMap  ; 
    int count ;
    
    public Cashier(int n, int discount, int[] products, int[] prices) {

        this.n = n ; 
        this.discount = discount ; 

        priceMap = new HashMap<>();

        for(int i = 0 ; i < products.length ; i++){
            priceMap.put(products[i] , prices[i]);
        }
        
        this.count = 0 ; 
        
    }
    
    public double getBill(int[] prod, int[] amount) {

        this.count++;
        double bill = 0.0 ; 

        for(int i = 0 ; i < prod.length ; i++){
            bill += (double) priceMap.get(prod[i]) * amount[i];
        }

        if(count % n == 0){
            double afterDiscount =  bill - (bill * this.discount) / 100;
            // System.out.println(afterDiscount);
            return afterDiscount ; 
        }

        
        return bill ; 
        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */