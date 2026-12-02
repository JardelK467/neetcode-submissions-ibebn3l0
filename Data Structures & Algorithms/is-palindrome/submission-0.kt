class Solution {
    fun isPalindrome(s: String): Boolean {
        if (s.isEmpty()) return false

        val originalString = s.trim().lowercase().filter {
            it.isLetterOrDigit() 
        }

        return originalString == originalString.reversed()
    }
}
