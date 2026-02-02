package com.example.algo.leetcode.p0001

import com.example.algo.Solver
import org.springframework.stereotype.Component

@Component
class ToSumKotlin : Solver {

    override fun id(): String {
        // lc-{problem number}-{language}
        return "lc-1-kt"
    }

    override fun solve() {
        val nums = intArrayOf(2, 7, 11, 15)
        val target = 9

        val result: IntArray = towSum(nums, target);
        println("${result[0]}, ${result[1]}")
    }

    fun towSum(nums: IntArray, target: Int): IntArray {
        // key가 배열 안의 값, value가 index
        val map = HashMap<Int, Int>()

        for (i in nums.indices) {
            val complement = target - nums[i]

            if (map.containsKey(complement)) return intArrayOf(map[complement]!!, i)
            map[nums[i]] = i
        }


        return intArrayOf();
    }


}