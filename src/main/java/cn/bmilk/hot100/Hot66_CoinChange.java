package cn.bmilk.hot100;

public class Hot66_CoinChange {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];

        for (int i = 1; i<=amount; i++ ){
            dp[i] = -1;
            for (int j = 0; j< coins.length ; j++){
                if(i - coins[j] < 0 || dp[i-coins[j]] == -1){
                    continue;
                }
                if(dp[i] == -1){
                    dp[i] = dp[i-coins[j]] +1;
                }else {
                    dp[i] = Math.min(dp[i],  dp[i-coins[j]] +1);
                }
            }

        }
        return dp[amount];

    }
}
