package november;

/*
* Given an array of integers nums and an integer target, return indices of the two numbers that add up to target.
Test Cases:
Input: nums = [2,7,11,15], target = 9
Output: [0,1]

Input: nums = [3,2,4], target = 6
Output: [1,2]

Input: nums = [3,3], target = 6
Output: [0,1]
* */

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {


    public static void main(String[] args) {
//        System.out.println( twoSum(new int[]{2,7,11,15}, 9));
//        System.out.println( twoSum(new int[]{3,2,4}, 6));
//        System.out.println( twoSum(new int[]{3,3}, 6));

        System.out.println(twoSumHashMap(new int[]{2, 7, 11, 15}, 9));
        System.out.println(twoSumHashMap(new int[]{3, 2, 4}, 6));
        System.out.println(twoSumHashMap(new int[]{3, 3}, 6));

    }

    public static int[] twoSum(int[] arr, int target) {
        int[] result = new int[2];
        for (int i = 0; i < arr.length; i++) {
            int currentInt = arr[i];
            for (int j = i + 1; j < arr.length; j++) {
                if (currentInt + arr[j] == target) {
                    result[0] = i;
                    result[1] = j;
                    System.out.println(Arrays.toString(result));
                    return result;
                }
            }
        }
        System.out.println(Arrays.toString(result));
        return result;
    }

    //  USING HASMAP
    public static int[] twoSumHashMap(int[] arr, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int compliment = target - arr[i];
            if (map.containsKey(compliment)) {
                int[] result = new int[2];
                result[0] = i;
                result[1] = map.get(compliment);
                System.out.println(Arrays.toString(result));
                return result;
           }
            map.put(arr[i], i);
        }

        return new int[]{-1, -1};
    }

}
