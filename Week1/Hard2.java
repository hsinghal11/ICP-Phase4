package Week1;

public class Hard2 {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = {3,4,-1,1};
        System.out.println(sol.firstMissingPositive(nums));
    }
}

class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for(int i=0; i<n; i++){
            while(i<n && nums[i]>0 && nums[i]<n && nums[i] != nums[nums[i]-1]){
                swap(nums, i, nums[i]-1);
            }
        }

        for(int i=0; i<n; i++){
            if(nums[i] != i+1) return i+1;
        }

        return n+1;
    }

    public void swap(int[] nums, int i, int j){
        int r = nums[i];
        nums[i] = nums[j];
        nums[j] = r;
    }
}
