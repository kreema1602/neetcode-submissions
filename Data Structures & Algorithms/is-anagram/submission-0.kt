class Solution {
    fun isAnagram(s: String, t: String): Boolean {    
        return toCharMap(s) == toCharMap(t)
    }

    fun toCharMap(s: String): HashMap<Char, Int> {
        val hs = hashMapOf<Char, Int>()
        for (i in s.indices){
            hs[s[i]] = (hs[s[i]] ?: 0) + 1
        }
        return hs;
    }
}
