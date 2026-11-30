class Solution {
    public int findMin(int[] arr) {
       int n = arr.length;
       int s = 0;
       int e = n-1;
       while( s < e ){
            int mid = s+(e-s)/2;
            if(arr[e] < arr[mid]){
                s = mid+1;
            }
            else{
                e = mid;
            }
       }
       return arr[s];
    }
}