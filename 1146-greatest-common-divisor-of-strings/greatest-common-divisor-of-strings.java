class Solution {
    public String gcdOfStrings(String str1, String str2) {
        int m=str1.length();
        int n=str2.length();
        int min=Math.min(m,n);
        for(int i=min-1;i>=0;i--){
            String s=str1.substring(0,i+1);
            if(m%(i+1)==0&&n%(i+1)==0){
                if(str1.replace(s,"").isEmpty()&&str2.replace(s,"").isEmpty()){
                    return s;
                }
            }
        }
        return "";
    }
}