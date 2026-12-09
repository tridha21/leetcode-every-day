class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i,j,s=0;
        i=0;
        //Arrays.sort(nums);
        j=nums.length -1;

        while(i<j){
            s=nums[i]+nums[j];
            if(s==target){
                return new int[]{i,j};
            }
            else if (s<target){
                i++;
            }
            else j--;
        }

        return new int[]{0,0};
    }
}