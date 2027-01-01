package cn.bmilk.hot100;

import java.util.AbstractQueue;
import java.util.LinkedList;
import java.util.Queue;

public class Hot65_NumSquares {


    public int numSquares(int n) {
        int[] dp = new int[n+1];

        dp[0] = 0;

        for (int i = 1; i <= n; i++){
            dp[i] = i;
            for (int j = 1; j * j <=i; j++){
                dp[i] = Math.min(dp[i-j*j]+1, dp[i]);
            }
        }
        return dp[n];
    }


    public int numSquares2(int n) {
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(n);
        int res = 1;
        while (!queue.isEmpty()){
            int  len = queue.size();
            for (int i =0; i< len; i++){
                Integer poll = queue.poll();

                for (int j = 1; j*j <= poll; j++){
                    if(j * j == poll){
                        return res;
                    }
                    queue.offer(poll - j*j);
                }
            }
            res++;
        }
        return -1;
    }
}
