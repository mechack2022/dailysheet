package march;

import java.util.Arrays;
import java.util.HashMap;

public class MarchWeekOne {
    public static void main(String[] args){
        System.out.println("Start something great");

//          System.out.println(twoSum(new int[]{1,2,3,4,5,6,7}, 7));
//          System.out.println(isPalindrome(121));
        System.out.println(longestCommonPrefix(new String[]{"flower","flow","flight"}));


    }

    public static int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i=0; i<nums.length; i++){
            int compliment = target - nums[i];
            if(map.containsKey(compliment)){
                return new int[]{i, map.get(compliment) };
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }

    public static  boolean isPalindrome(int x) {
        // covert to arr of string
        String inputInString = Integer.toString(x);
        char[] charArray = inputInString.toCharArray();
        System.out.println("charArray " + Arrays.toString(charArray));
        int start = 0;
        int end = charArray.length -1;
        while(start<=end){
            if(charArray[start] != charArray[end]){
                return false;
            }
            start = start + 1;
            end = end - 1;
        }
        return true;
    }

    /**Example 1:

     Input: strs = ["flower","flow","flight"]
     Output: "fl"
     Example 2:

     Input: strs = ["dog","racecar","car"]
     Output: ""
     Explanation: There is no common prefix among the input strings.
     */
    public static  String longestCommonPrefix(String[] strs) {
        String result ="";
        if(strs.length <=1){
            return "";
        }
            for(int i=0; i<strs.length; i++){
                char el = strs[0].charAt(i);

                for(int j=1; j<strs.length; j++){
                    if(i>=strs[j].length() || strs[j].charAt(i) != el){
                        return result;
                    }
                }
                result += el;
          }

        return result;
    }
}
