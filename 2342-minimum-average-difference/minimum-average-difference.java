class Solution {
    public int minimumAverageDifference(int[] nums) {
       int n = nums.length;
        long[] prefix = new long[n];
        long[] suffix = new long[n];
        prefix[0] = nums[0];
        suffix[n-1] = 0;
        for(int i = 1;i<n;i++){
            prefix[i] = prefix[i-1]+nums[i];
        }
        for(int i = n-2;i>=0;i--){
            suffix[i] = suffix[i+1] + nums[i+1];
        }
        long ans = Integer.MAX_VALUE;
        int idx = -1;
        for(int i = 0;i<n;i++){
            long leftavg = prefix[i]/(i+1);
            long rightavg = (i==n-1) ? 0: suffix[i]/(n-i-1);
            long diff = Math.abs(leftavg-rightavg);
            if(diff<ans){
                ans = diff;
                idx = i;
            }
        }
        return idx;
    }
}