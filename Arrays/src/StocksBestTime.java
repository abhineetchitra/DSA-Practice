public class StocksBestTime {
    public static void main(String[] args) {
        int [] sP = {7,1,5,3,6,4};
        buyAndSell(sP);
    }
    public static void buyAndSell (int [] sP){
        int maxProfit=0, cost=Integer.MAX_VALUE;
        for(int i=0; i<sP.length; i++){
            if(cost<sP[i]){
                int profit = sP[i]-cost;
                maxProfit = Math.max(profit, maxProfit);
            } else {
                cost=sP[i];
            }
        }
        System.out.println(("Maximum Profit: "+ maxProfit));
    }
}
