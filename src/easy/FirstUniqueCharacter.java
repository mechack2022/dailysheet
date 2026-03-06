package easy;

/*Given a string s, find the first non-repeating character in it and return its index. If it does not exist, return -1.



Example 1:

Input: s = "leetcode"

Output: 0

Explanation:

The character 'l' at index 0 is the first character that does not occur at any other index.

Example 2:

Input: s = "loveleetcode"

Output: 2

Example 3:

Input: s = "aabb"

Output: -1*/

import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FirstUniqueCharacter {



    public static void main(String[] args) {
        System.out.println(firstUniqChar("leetcode"));
        System.out.println(firstUniqChar("loveleetcode"));
    }
        public static int firstUniqChar(String s) {

            HashMap<Character, Integer> map = new HashMap<>();
            // convert to character\
             for(char c : s.toCharArray()){
                    map.put(c, map.getOrDefault(c, 0)  + 1);
                 }
               System.out.println(map);
              for(int i =0; i< s.length(); i++){
                char el = s.charAt(i);
                if(map.get(el) == 1) {
                    return i;
                }
               }
              return -1;
             }
            // create hashMap to old the key and value

}
