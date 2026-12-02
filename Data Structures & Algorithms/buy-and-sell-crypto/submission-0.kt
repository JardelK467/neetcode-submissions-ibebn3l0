class Solution {
    fun maxProfit(prices: IntArray): Int {
        var left = 0
        var right = 0
        var profit = 0

        for (right in prices.indices) {
            if (prices[right] < prices[left]) {
                left = right
            } else {
                profit = maxOf(profit, prices[right] - prices[left])
            }
        }

        return profit
    }
}