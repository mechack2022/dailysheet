package easy;

import java.util.ArrayList;
import java.util.Arrays;

public class RemoveElement {

    public int removeElement(int[] nums, int val) {
        int k = 0;
        for(int i=0; i <= nums.length-1; i++){
          if(nums[i] != val){
              nums[k] = nums[i];
              k++;
          }
        }
        return k;
    }
}
