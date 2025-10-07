import java.util.*;
class LongestIncreasingSubsequence {
    public static int FIND(int[] nums) {
        int n=nums.length;
        if(n==0) return 0;
        int[] dp=new int[n];
        Arrays.fill(dp,1);
        int maxlen=1;
        for(int i=1;i<n;i++){
            for(int j=0;j<i;j++){
                if(nums[i]>nums[j]){
                    dp[i]=Math.max(dp[i],dp[j]+1);
                }
            }
            maxlen=Math.max(maxlen,dp[i]);
        }
        return maxlen;
    }
    public static void main(String[] args) {
        int[] nums = {10, 9, 2, 5, 3, 1, 18};
        System.out.println(FIND(nums)); 
    }
}














