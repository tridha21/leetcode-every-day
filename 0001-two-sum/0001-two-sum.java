class Solution {
    public int[] twoSum(int[] nums, int target) {
        int j,d=0,n;
        n=nums.length;

        HashMap<Integer, Integer> hm= new HashMap<>();

        // for(int i: nums){
        //     hm.put(i);
        // }

        for(j=0;j<n;j++){
            d=target - nums[j];

            if(hm.containsKey(d)){
                return new int []{j,hm.get(d)};
            }
            hm.put(nums[j],j);
        }
        
        return new int []{};
    }
}