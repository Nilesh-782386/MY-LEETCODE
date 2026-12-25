class Solution {

    int ans( int arr[] , int tar ,int idx){

    
    if(idx == arr.length){

     if(tar == 0 ) return 1;
    }
   if(idx >= arr.length)return 0;

    int take =     ans( arr, tar+arr[idx], idx+1);
    int notTake =  ans( arr, tar-arr[idx], idx+1);

    return take + notTake;
    }

    public int findTargetSumWays(int[] arr, int tar) {

     return ans(arr , tar , 0);

    }
}