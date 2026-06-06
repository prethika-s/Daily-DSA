import java.util.*;
package 06062026(Arrays);
class StockBuyAndSell2{
    public int maxProfit(int prices[]) {
        // code here
        int N = prices.length;
        int prev = prices[0];
        int prevSell = 0;
        int largest = 0;
        int amt = 0;
        for(int i=1; i<N; i++){
            int curr = prices[i];
            if(prevSell>curr || prev>curr){
                prev = curr;
                prevSell = 0;
                amt+= largest;
                largest = 0;
                continue;
            }
            largest = curr-prev;
            prevSell = curr;
        }
        amt+= largest;
        return amt;
    }
    public static void main(String[] args){
        int[] arr = new int[]{2,3,4,5,6,7};
        int amt = maxProfit(arr);
    }
}