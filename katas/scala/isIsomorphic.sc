// 205. Isomorphic Strings
// Attempted
// Easy
// Topics
// Given two strings s and t, determine if they are isomorphic.
//
// Two strings s and t are isomorphic if the characters in s can be replaced to get t.
//
// All occurrences of a character must be replaced with another character while preserving the order of characters. No two characters may map to the same character, but a character may map to itself.

// first thought is
// to be isomorphic
// miles
// james

// so, we need to iterate (n), track indexes for each character.
// we essnetially just need to ensure that given each char has the same collection of indexes for both bords.

// the problem, is verification: we need a fast way to fetch the collection for char.
// so: I think: two hashmaps:
// then hash the values for a comparison
// problem is: o time, o space.

object Solution {
  def isIsomorphic(s: String, t: String): Boolean = {
    val sMap = HashMap[Int, String]()
    val sMap = HashMap[Int, Boolean]()
    if (s.length() != t.length) {
      return false
    }

    //

  }
}

// So, naive solution is:
// lengths must be the same
// hashset for each, hash vlaues amd compre
