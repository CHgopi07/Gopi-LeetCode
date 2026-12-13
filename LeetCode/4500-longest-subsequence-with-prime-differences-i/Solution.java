class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n=nums.length;
        boolean[] isPrime=sieveOfEratosthenes(n);
        int[]dp=new int[n];
        Arrays.fill(dp,1);
        int ans=1;
        for(int i=1;i<n;i++){
            for(int j=0;j<i;j++){
                if(isPrime[i-j]){
                    dp[i]=Math.max(dp[i],dp[j]+1);
                }
                ans=Math.max(ans,dp[i]);
            }
        }
            return ans;
        }
        private boolean[] sieveOfEratosthenes(int maxN){
            boolean[] prime=new boolean[maxN + 1];
        Arrays.fill(prime,true);
        if(maxN>=0)prime[0]=false;
        if(maxN>=1)prime[1]=false;
        for(int p=2; p*p<=maxN;p++){
            if(prime[p]){
                for(int multiple=p*p;multiple<=maxN;multiple+=p){
                    prime[multiple]=false;
                }
            }
        }
        return prime;
        }
        
    }
