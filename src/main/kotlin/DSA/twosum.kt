package DSA

fun twoSum(nums: IntArray, target: Int): IntArray {
    val map = mutableMapOf<Int, Int>() // value -> index
    for (i in nums.indices) {

        val need = target - nums[i]

        if (map.containsKey(need)) {

            return intArrayOf(map[need]!!, i) // pair পাওয়া গেছে

        }
        map[nums[i]] = i // বর্তমান মান map এ রাখি
    }
    return intArrayOf()
}

fun main() {
    val nums = intArrayOf(2, 7, 11, 15)
    val target = 9
    val ans = twoSum(nums, target)
    println("${ans[0]} ${ans[1]}")
    // Output: 0 1 (কারণ nums[0] + nums[1] = 9)
}
