class Solution {
    public int findCenter(int[][] edges) {


    int n = edges.length;

    int max = 0;
      for( int i =0;i<n;i++){
        
        int u = edges[i][0];
        int v = edges[i][1];
        max = Math.max( max ,Math.max( u , v));
      }

        int end[] = new  int[max+1];
         for( int i =0;i<n;i++){
        
        int u = edges[i][0];
        int v = edges[i][1];
      end[u]++;
      end[v]++;
         }

     
      for( int i = 1;i<end.length;i++){
       
       if(end[i] == n) return i;
      }

      return 0;
      
    }
}