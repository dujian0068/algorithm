package cn.bmilk.hot100;

public class Hot58_MaxProfit {

    public int maxProfit(int[] prices) {
        int res = 0;
        int before = Integer.MAX_VALUE;
        for (int price : prices){
            res = Math.max(price-before, res);
            before = Math.min(before, price);
        }
        return res;
    }
}
