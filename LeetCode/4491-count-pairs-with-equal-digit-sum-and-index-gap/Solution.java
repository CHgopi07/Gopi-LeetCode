class Solution {
    public long countPairs(int[] nums, int d) {
        int n=nums.length;
        Map<Integer, Long> countByDigitSum=new HashMap<>();
        long ans=0;
        for(int j=0;j<n;j++){
            if(j>=d){
                int eligibleSum=digitSum(nums[j-d]);
                countByDigitSum.put(eligibleSum,countByDigitSum.getOrDefault(eligibleSum,0L)+1L);
            }
                    int currentSum=digitSum(nums[j]);
                    ans+=countByDigitSum.getOrDefault(currentSum,0L);
                }
                return ans;
            }
            private int digitSum(int x){
                int sum=0;
            while(x>0){
                sum +=x%10;
                x/=10;
            }
            return sum;
            }
        }
        
    
