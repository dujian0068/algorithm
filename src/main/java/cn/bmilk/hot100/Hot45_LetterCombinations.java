package cn.bmilk.hot100;

import java.util.*;

public class Hot45_LetterCombinations {

    public static void main(String[] args) {
        Hot45_LetterCombinations hot45LetterCombinations = new Hot45_LetterCombinations();
        List<String> strings = hot45LetterCombinations.letterCombinations("23");
        System.out.println(strings.toString());
    }

    public List<String> letterCombinations(String digits) {

        String[] mapping = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        List<String> res = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        build(digits, sb, 0, res, mapping);
        return res;
    }

    public void  build(String digits, StringBuilder sb, int i, List<String> res, String[] mapping){
        if(i >= digits.length()){
            res.add(sb.toString());
            return;
        }
        for (Character c : mapping[digits.charAt(i) - '0'].toCharArray()){
            sb.append(c);
            build(digits, sb, i+1, res, mapping);
            sb.deleteCharAt(sb.length()-1);
        }
    }


}
