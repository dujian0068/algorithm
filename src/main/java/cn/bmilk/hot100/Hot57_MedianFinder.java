package cn.bmilk.hot100;

import javax.swing.*;
import java.util.PriorityQueue;

public class Hot57_MedianFinder {
    PriorityQueue<Integer> little;
    PriorityQueue<Integer> big;

    public Hot57_MedianFinder() {
        little = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        big = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if(little.size() > big.size()){
            big.offer(num);
        }else {
            little.offer(num);
        }
        swap();
    }

    public double findMedian() {

        if(little.size() == big.size()){
            if(little.isEmpty()){
                return 0;
            }
            return (double) (little.peek() + big.peek()) /2;
        }
        if(little.size() > big.size()){
            return little.peek();
        }
        return big.size();
    }

    private void swap(){
        if(little.isEmpty() || big.isEmpty()){
            return;
        }
        while (little.peek() > big.peek()){
            Integer bigN = little.poll();
            Integer littleN = big.poll();
            big.offer(bigN);
            little.offer(littleN);
        }
    }
}
