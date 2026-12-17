package com.interview;

import java.util.*;

public class Solution {


    public int evaluate(List<String> tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        List<String> operators = List.of("+", "-", "*", "/");

//        if (tokens.size() == 1){
//            return tok
//        }

        for (String token : tokens ){
            if (operators.contains(token)){
                Integer secondParam = stack.pop();
                Integer firstParam = stack.pop();
                stack.push(evaluateOperation(firstParam, secondParam, token));
            } else {
                try {
                    stack.push(Integer.valueOf(token));
                } catch (NumberFormatException e){
                    throw new IllegalArgumentException("error");
                }
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("error");
        }
        return stack.pop();
    }

    Integer evaluateOperation(Integer firstParam, Integer secondParam, String operator) {

        switch (operator) {
            case "+":
                return firstParam + secondParam;
            case "-":
                return  firstParam - secondParam;
            case "/":
                return  firstParam / secondParam;
            case "*":
                return  firstParam * secondParam;
            default:
                throw new IllegalArgumentException("something wrong");
        }
    }


    // Example: Two Sum using Java 21 features
    // public int[] twoSum(int[] nums, int target) {
    //     var map = new java.util.HashMap<Integer, Integer>();
    //     for (int i = 0; i < nums.length; i++) {
    //         var complement = target - nums[i];
    //         if (map.containsKey(complement)) {
    //             return new int[]{map.get(complement), i};
    //         }
    //         map.put(nums[i], i);
    //     }
    //     return new int[]{};
    // }

    // // Example record (Java 16+)
    // public record Pair<K, V>(K key, V value) {}

    // // Example using List.of()
    // public List<String> getDefaultItems() {
    //     return List.of("item1", "item2", "item3");
    // }

    public HashMap<String, String> memory = new HashMap<>();

    public String setValueInMemory(String key, String value){
        // set(key, value);
        memory.put(key, value);
        return value;
    }


    public String getValue(String key){
        // set(key, value);
        try {

            String result = memory.get(key);
            return memory.get(key);
        } catch (Exception e){
            throw new IllegalArgumentException();
        }

    }

    public String deleteValue(String key){
        // set(key, value);
        try {
            return memory.remove(key);
        } catch (Exception e){
            throw new IllegalArgumentException();
        }
    }
}
