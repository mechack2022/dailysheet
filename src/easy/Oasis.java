package easy;

import java.util.*;

public class Oasis {

    public static void main(String[] args) {
        /*Question:  Group Anagrams

Given an array of strings strs, group the anagrams together.
You can return the answer in any order.

Example 1:

Input: strs = ["eat","tea","tan","ate","nat","bat"]

Output: [["bat"],["nat","tan"],["ate","eat","tea"]]

Explanation:

There is no string in strs that can be rearranged to form "bat".
The strings "nat" and "tan" are anagrams as they can be rearranged to form each other.
The strings "ate", "eat", and "tea" are anagrams as they can be rearranged to form each other.
Example 2:

Input: strs = [""]

Output: [[""]]

Example 3:

Input: strs = ["a"]

Output: [["a"]]



Constraints:

1 <= strs.length <= 104
0 <= strs[i].length <= 100
strs[i] consists of lowercase English letters.

Solution

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

    }
}
*/

        System.out.println(groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"}));
        System.out.println(groupAnagrams(new String[]{"eat","tea","tan","ate","nat","bat"}));
    }
     public static List<List<String>> groupAnagrams(String[] input){

         Map<String, List<String>> inputMap = new HashMap<>();
         for(int i =0; i< input.length; i++){
             String el = input[i];
             char[] chars = el.toCharArray();
             Arrays.sort(chars);
             String sorted = new String(chars);
//             System.out.println(sorted);
             if(!inputMap.containsKey(sorted)){
                 inputMap.put(sorted, new ArrayList<>());
             }
             inputMap.computeIfAbsent(sorted, k -> new ArrayList<>()).add(el);
         }
       return new ArrayList<>(inputMap.values());
     }
}











