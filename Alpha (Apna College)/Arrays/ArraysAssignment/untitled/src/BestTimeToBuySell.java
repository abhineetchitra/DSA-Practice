public class BestTimeToBuySell {
    public static int buySell(int [] prices){
        int maxx=0, cost=Integer.MAX_VALUE;
        for(int i=0; i< prices.length; i++){
            if(cost<prices[i]){
                int profit=prices[i]-cost;
                maxx= Math.max(profit, maxx);
            } else {
                cost=prices[i];
            }
        }
        return maxx;
    }

    public static void main(String[] args) {
        int[] price={7, 1, 4, 3, 5};
        System.out.println("max profit will be: " + buySell(price));
    }
}
