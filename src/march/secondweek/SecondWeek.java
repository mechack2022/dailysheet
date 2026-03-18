package march.secondweek;

import java.util.*;

public class SecondWeek {

     public static void main(String[] args){
//         System.out.println("We are goof");
//         System.out.println(removeDuplicates(new int[]{1,1,2}));
//         System.out.println(removeDuplicates(new int[]{0,0,1,1,1,2,2,3,3,4}));

//         System.out.println(removeElement(new int[]{3,2,2,3}, 2));
         System.out.println(strStr("sadbutsad","sad"));

     }

    public static int removeDuplicates(int[] nums) {

        LinkedHashMap<Integer, Integer> map = new LinkedHashMap<>();

        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int index = 0;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            nums[index] = entry.getKey();
            index++;
        }

        System.out.println("map result " + map);
        System.out.println("expected Array " + Arrays.toString(nums));

        return index;
    }

    public static int removeElement(int[] nums, int val) {
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[index] = nums[i];
                index++;
            }
        }
        System.out.println("nums :" + Arrays.toString(nums));
        return index;
    }


//    Given two strings needle and haystack, return the index of the first occurrence of needle in haystack, or -1
//    if needle is not part of haystack.
//    Example 1:
//
//    Input: haystack = "sadbutsad", needle = "sad"
//    Output: 0
//    Explanation: "sad" occurs at index 0 and 6.
//    The first occurrence is at index 0, so we return 0.
//    Example 2:
//
//    Input: haystack = "leetcode", needle = "leeto"
//    Output: -1
//    Explanation: "leeto" did not occur in "leetcode", so we return -1.
//
//
//    Constraints:
//
//            1 <= haystack.length, needle.length <= 104
//    haystack and needle consist of only lowercase English characters.

    public static int strStr(String haystack, String needle) {
          if(needle.length() > haystack.length()){
              return -1;
          }
         for(int i=0; i<haystack.length() - needle.length(); i++){
           if( haystack.substring(i, i + needle.length()).equals(needle)){
               return i;
           }
         }
     return -1;
    }

//    Next should be this
//    array: [2, 1, 5, 2, 3, 2]  find smallest subarray with sum >= 7
//
//    left=0, right moves right expanding window until sum >= 7
//    then left moves right shrinking window until sum < 7
//    repeat
}
