class Cashier {
    int n;
    int discount;
    int customerCount;
    HashMap<Integer, Integer> price = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        for(int i = 0; i < products.length; i++){
            price.put(products[i],prices[i]);
        }
    }
    public double getBill(int[] product, int[] amount) {
        double ans = 0;
        customerCount++;
        for(int i = 0; i < product.length; i++){
            ans += (price.get(product[i]) * amount[i]);
        }
        if(customerCount % n == 0){
            ans = ans * ((100.0 - discount) / 100);
        }
        return ans;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */