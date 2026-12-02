class Solution {
    public static int helper(int [] num){
        int n = num.length;
        int [] dp = new int [n+1];
        dp[0] = 0;
        dp[1] = num[0];
        for(int i=2;i<=n;i++){
            dp[i] = Math.max(dp[i-1],dp[i-2]+num[i-1]);
        }
        return dp[n];
    }
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        int [] case1 = new int [nums.length-1];
        for(int i=0;i<nums.length-1;i++){
            case1[i] = nums[i];
        }
        int [] case2 = new int [nums.length-1];
        for(int i=0;i<nums.length-1;i++){
            case2[i] = nums[i+1];
        }
        return Math.max(helper(case1),helper(case2));
    }
}
