class Solution {
    public String mergeAlternately(String word1, String word2) {   
        String ans="";
        int m=word1.length();
        int n=word2.length();
        int min=Math.min(m,n);
        for(int i=0;i<min;i++){
            ans=ans+word1.charAt(i);
            ans=ans+word2.charAt(i);
        }
        for(int i=min;i<m;i++){
            ans=ans+word1.charAt(i);
        }
        for(int i=min;i<n;i++){
            ans=ans+word2.charAt(i);
        }
        return ans;
    }
}