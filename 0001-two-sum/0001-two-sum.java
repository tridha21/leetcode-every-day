class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i,j,d=0,n;
         n=nums.length;

        int res[]=new int[2];

        for(i=0;i<n;i++){
            for(j=i+1;j<n;j++){
                if(nums[i]+nums[j]==target){
                    res[0]=i;
                    res[1]=j;
                }
            }
        }
        return res;
        

        // HashMap<Integer, Integer> hm= new HashMap<>();

        // // for(int i: nums){
        // //     hm.put(i);
        // // }

        // for(j=0;j<n;j++){
        //     d=target - nums[j];

        //     if(hm.containsKey(d)){
        //         return new int []{j,hm.get(d)};
        //     }
        //     hm.put(nums[j],j);
        // }
        
        // return new int []{};


    }
}