package cn.bmilk.hot100;

import java.util.Stack;

public class Hot52_IsValid {

    public boolean isValid(String s) {

        Stack<Character> stack = new Stack<>();
        char[] charArray = s.toCharArray();

        for (char c : charArray){

            if(c == '}'){
                if(stack.isEmpty() || stack.peek() !='{'){
                    return false;
                }
                stack.pop();
            }else if( c == ')'){
                if(stack.isEmpty() || stack.peek() !='('){
                    return false;
                }
                stack.pop();
            }else if(c == ']'){
                if(stack.isEmpty() || stack.peek() !='['){
                    return false;
                }
                stack.pop();
            }else {
                stack.push(c);
            }
        }
        return stack.isEmpty();
    }
}
