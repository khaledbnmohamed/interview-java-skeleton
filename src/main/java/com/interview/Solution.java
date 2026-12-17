package com.interview;

import java.util.*;

public class Solution {

    // 4 requiremets
    // +, - , * , / -> else throw Illegal
    // input 1 string
    // reverse Reverse Polish notation

    // 3 − 4 + 5 becomes 3 4 − 5 +  -> 4
    // 3,4------4,3-> 3-4 => -1->pushed? , stackpop2 (operator) stackpop1 -> stack.push(result)
    // -1,5+ ->() -1+5 = 4 ?
    // inputs, limitation, requir4, input is a single string, output 1 int
    // empty string -> throw error
    //

    public int evaluate(String tokens) {
//        ["5", "3", "-"]
        Deque<Integer> stack= new ArrayDeque<>();

        char[] tokensChars = tokens.toCharArray();
        ArrayList<String> tokensList = new ArrayList<>();
        for ( int i=0 ; i < tokensChars.length ; i++ ) {
            tokensList.add(String.valueOf(tokensChars[i]));
        }

        List<String> operations = List.of("+", "-", "*", "/");
        for ( String token : tokensList ){
            if(operations.contains(token)){
                Integer secondParam = stack.pop();
                Integer firstParam = stack.pop();
                stack.push(evalauteOperation(firstParam, secondParam, token));

            } else {
                try {
                    stack.push(Integer.valueOf(token));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("error");
                }
            }
        }
        if(stack.size() != 1 ){
            throw new IllegalArgumentException("Wrong input");
        }
        return stack.pop();

    }

    Integer evalauteOperation(Integer firstParam, Integer secondParam, String operator) {
        switch (operator){
            case "+":
                return firstParam + secondParam;
            case "-":
                return firstParam - secondParam;
            case "*":
                return firstParam * secondParam;
            case "/":
                return firstParam / secondParam;
            default:
                throw new IllegalArgumentException("Wrong Input");
        }
    }
}
