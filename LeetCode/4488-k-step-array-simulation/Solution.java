class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n=nums.length;
        for(int step=0;step<k;step++){
            int[]updated=new int[n];
            for(int i=0;i<n;i++){
                int delta=0;
                if(i>0&&nums[i]>nums[i-1]){
                    delta+=1;
                }
                if(i<n-1&&nums[i]<=nums[i+1]){
                    delta-=1;
                }
                updated[i]=nums[i]+delta;
            
        }
        nums=updated;
        
    }
    return nums;
}
}