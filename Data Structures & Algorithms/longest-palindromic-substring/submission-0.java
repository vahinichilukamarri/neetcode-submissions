class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        boolean [][] dp = new boolean [n+1][n+1];
        for(int i=0;i<=n;i++){
            dp[i][i] = true;
        }
        int maxLen = 1;
        int start = 0;
        for(int i=n-1;i>=0;i--){
            for(int j=i+1;j<n;j++){
                if(s.charAt(i)==s.charAt(j)){
                    if(j-i==1 || dp[i+1][j-1]){
                        dp[i][j] = true;
                        int len = j-i+1;
                        if(maxLen<len){
                            maxLen = len;
                            start = i;
                        }
                    }
                }
            }
        }
        return s.substring(start,start+maxLen);
    }
}
