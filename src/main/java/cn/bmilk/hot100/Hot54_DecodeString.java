package cn.bmilk.hot100;

import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class Hot54_DecodeString {
    public String decodeString(String s) {
        Stack<Character> stack = new Stack<>();

        int i= 0;
        while (i < s.length()){
            if(s.charAt(i) == ']'){
                List<Character> charList = new LinkedList<>();
                while (stack.peek() != '['){
                    charList.addFirst(stack.pop());
                }
                stack.pop();

                Stack<Character> numStack = new Stack<>();
                while (!stack.isEmpty() && stack.peek() >= '0' && stack.peek() <='9'){
                    numStack.push(stack.pop());
                }
                int times = 0;
                while (!numStack.isEmpty()){
                    times = times * 10 + (numStack.pop() -'0');
                }
                while (times >0){
                    for (char c : charList){
                        stack.push(c);
                    }
                    times--;
                }
            }else {
                stack.push(s.charAt(i));
            }
            i++;
        }

        StringBuilder stringBuilder = new StringBuilder();
        while (!stack.isEmpty()){
            stringBuilder.append(stack.pop());
        }
        return stringBuilder.reverse().toString();

    }
}
