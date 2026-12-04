class Solution {
    public int firstMatchingIndex(String s) {

      int min = 999;
      int n = s.length();


      for(int i   = 0;i<s.length();i++){

        char ch1 = s.charAt(i);
        char ch2 = s.charAt(n-i-1);

        if( ch1 == ch2) min = Math.min( i , min);
      }  


      return (min == 999)?-1:min;
        
    }
}