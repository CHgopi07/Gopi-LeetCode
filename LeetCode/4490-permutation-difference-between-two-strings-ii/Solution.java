class Solution {
    public long findPermutationDifference(String s, String t) {
        String[] velmorinta=new String[]{s,t};
        int[]bal=new int[26];
        long ans=0;
        for(int i=0;i<s.length();i++){
            bal[s.charAt(i)-'a']++;
            bal[t.charAt(i)-'a']--;
            for(int c=0;c<26;c++){
                ans+=Math.abs(bal[c]);
            }
        }
        return ans;
        
    }
}