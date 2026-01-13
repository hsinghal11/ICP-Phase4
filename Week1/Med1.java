package Week1;

import java.util.*;

public class Med1 {
    public static void main(String[] args) {
        int[] nums = {-1,0,1,2,-1,-4};
        System.out.println(threeSum(nums));
    }
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;
        for(int i=0; i<n-2; i++){
            if(i > 0 && nums[i] == nums[i-1]) continue;
            int first = nums[i];
            int si = i+1;
            int ei = n-1;
            while(si < ei){
                if((first + nums[si] + nums[ei]) == 0){
                    res.add(Arrays.asList(nums[i],nums[si],nums[ei]));
                    ei--;
                    si++;
                    while(si < ei && nums[ei] == nums[ei+1]) ei--;
                    while(si < ei && nums[si] == nums[si-1]) si++;
                }else if ((first + nums[si] + nums[ei])>0){
                    ei--;
                }else{
                    si++;
                }
            }
        }
        return res;
    }
}
