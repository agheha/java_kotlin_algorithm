package com.example.algo.leetcode.p0001;

import com.example.algo.Solver;
import org.springframework.stereotype.Component;

import java.util.HashMap;

/*
    Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.

    You may assume that each input would have exactly one solution, and you may not use the same element twice.

    You can return the answer in any order.

    Example 1:

    Input: nums = [2,7,11,15], target = 9
    Output: [0,1]
    Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
    Example 2:

    Input: nums = [3,2,4], target = 6
    Output: [1,2]
    Example 3:

    Input: nums = [3,3], target = 6
    Output: [0,1]


    Constraints:

    2 <= nums.length <= 104
    -109 <= nums[i] <= 109
    -109 <= target <= 109
    Only one valid answer exists.

 */
@Component
public class ToSumJava implements Solver {

    @Override
    public String id() {
        // lc-{problem number}-{language}
        return "lc-1-java";
    }

    @Override
    public void solve() {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = twoSum(nums, target);
        System.out.println(result[0] + ", " + result[1]);
    }

    private int[] twoSum(int[] nums, int target) {
        // key가 배열 안의 값, value가 index
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            // target = nums[i] + complement 가 되어야 하니 있는지 체크
            if (map.containsKey(complement)) return new int[] { map.get(complement), i };
            map.put(nums[i], i);
        }

        return new int[] {};
    }


}
