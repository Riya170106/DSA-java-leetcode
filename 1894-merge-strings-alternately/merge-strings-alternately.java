class Solution {
    public String mergeAlternately(String word1, String word2) {   
        String ans="";
        int m=word1.length();
        int n=word2.length();
        int i=0;
        int j=0;
        while(i<m||j<n){
            if(i<m){
                ans=ans+word1.charAt(i);
                i++;
            }
            if(j<n){
                ans=ans+word2.charAt(j);
                j++;
            }
        }
        return ans;
    }
}