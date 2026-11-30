class Solution {
    public int maxSubArray(int[] arr) {
        int n = arr.length;
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        for(int i=0;i<n;i++){
            currSum = Math.max(currSum+arr[i],arr[i]);
            maxSum = Math.max(maxSum,currSum);
        }
        return maxSum;
    }
}