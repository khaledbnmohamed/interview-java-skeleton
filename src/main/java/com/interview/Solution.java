package com.interview;

import java.util.List;

public class Solution {

    // Example: Two Sum using Java 21 features
    public int[] twoSum(int[] nums, int target) {
        var map = new java.util.HashMap<Integer, Integer>();
        for (int i = 0; i < nums.length; i++) {
            var complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }

    // Example record (Java 16+)
    public record Pair<K, V>(K key, V value) {}

    // Example using List.of()
    public List<String> getDefaultItems() {
        return List.of("item1", "item2", "item3");
    }
}
