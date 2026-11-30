package HashTables;

import java.util.HashMap;
import java.util.Map;

class Cashier {

    private Map<Integer,Integer> productToPrices=new HashMap<>();
    int n;
    int discount;
    int curCustomer=0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        for(int i=0;i<products.length;++i){
            productToPrices.put(products[i],prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        curCustomer++;
        System.out.println(curCustomer+" "+n);
        double total=0;
        for(int i=0;i<product.length;++i){
            int price=productToPrices.get(product[i]);
            double curPrice=(double)amount[i]*(double)price;
            total+=curPrice;
        }
        if(curCustomer%n==0){
            return total*((double)(100-discount)/100);
        }
        return total;
    }
}
