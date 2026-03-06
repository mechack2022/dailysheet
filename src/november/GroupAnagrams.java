package november;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/*Given an array of strings, group the anagrams together.
Test Cases:
Input: strs = ["eat","tea","tan","ate","nat","bat"]
Output: [["bat"],["nat","tan"],["ate","eat","tea"]]

Input: strs = [""]
Output: [[""]]

Input: strs = ["a"]
Output: [["a"]]
*/

public class GroupAnagrams {

    public static void main(String[] args){
        System.out.println(groupAnagram(new String[]{"eat","tea","tan","ate","nat","bat"}));
    }

    public static List<List<String>> groupAnagram(String[] input){
      // sort the arays of string
//        List<String, List<String>> result = new ArrayList<>();

        HashMap<String, List<String>> map = new HashMap<>();

        for(String s : input) {
            char[] elChar = s.toCharArray();
            System.out.println("not sorted: " + Arrays.toString(elChar));
            Arrays.sort(elChar);
            System.out.println("sorted: " + Arrays.toString(elChar));

            // convert back to string
            String sorted = new String(elChar);
            System.out.println(sorted);

            if(!map.containsKey(sorted)){
                map.put(sorted, new ArrayList<>());
            }

        }
//        System.out.println(sorted);
            return null;
        }
}
