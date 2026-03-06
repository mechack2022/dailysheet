package dec;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class RotateArray {

      public static void main(String[] args){
          System.out.println("Start something great");

//          System.out.println(rotate(new int[]{1,2,3,4,5,6,7}, 4));

//          System.out.println(isTargetPreset(new int[]{1,2,3,4,5,6,7}, 7));


      }
    public static void rotate(int[] nums, int k) {
        if(k > nums.length)
            k=k%nums.length;

        int[] result = new int[nums.length];
        for(int i=0; i < k; i++){
            result[i] = nums[nums.length-k+i];
        }
        int j=0;
        for(int i=k; i<nums.length; i++){
            result[i] = nums[j];
            j++;
        }
        System.arraycopy( result, 0, nums, 0, nums.length );
    }

    public static boolean isTargetPreset(int[] arr, int target){
           int[]  sortedArray = Arrays.stream(arr).sorted().toArray();
          int start = 0;
          int end = sortedArray.length - 1;
        System.out.println("We are here");
          while(start <= end ){
              int mid = start + (end - start)/2;
              System.out.println("We are here1");
              if(target == sortedArray[mid]){
                  return true;
              }
              else if(target >sortedArray[mid]) {
                  start = mid + 1;
              }else if(target < sortedArray[mid]){
                  end = mid - 1;
              }
          }
          return false;
    }
}
