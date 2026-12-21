class Solution {
    public String mergeAlternately(String word1, String word2) {   
        StringBuilder ans=new StringBuilder();
        int m=word1.length();
        int n=word2.length();
        int i=0;
        while(i<m||i<n){
            if(i<m){
                ans.append(word1.charAt(i));
            }
            if(i<n){
                ans.append(word2.charAt(i));
            }
            i++;
        }
        return ans.toString();
    }
}