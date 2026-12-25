package cn.bmilk.hot100;

import java.util.Stack;

public class Hot55_DailyTemperatures {

    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<>();

        int[] res = new int[temperatures.length];
        for (int i = 0; i< temperatures.length; i++){
            if (stack.isEmpty() || temperatures[stack.peek()] >= temperatures[i]){
                stack.push(i);
            }else {
                while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]){
                    Integer pop = stack.pop();
                    res[pop] = i -pop;
                }
                stack.push(i);
            }
        }
        return res;

    }
}
