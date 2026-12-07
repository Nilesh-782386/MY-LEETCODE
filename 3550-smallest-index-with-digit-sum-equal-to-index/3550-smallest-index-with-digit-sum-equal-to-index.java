class Solution {

     int digitSum( int n){
        int k  = 0;

        while( n > 0){
            k += (n%10);
            n = n/10;
        }

        return k;
     }
    public int smallestIndex(int[] nums) {



      for( int i = 0;i<nums.length;i++){

        if(i == digitSum(nums[i])) return i;
      }  

      return -1;
    }
}