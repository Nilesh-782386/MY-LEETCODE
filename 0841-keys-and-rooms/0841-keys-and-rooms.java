class Solution {

     static  void  bfs( int st , List<List<Integer>> rooms , boolean visit[] , int n ){


      Queue<Integer>q = new LinkedList<>();

      q.add(st);
      visit[st] = true;

      while(!q.isEmpty()){

        int top = q.poll();

        for( int num : rooms.get(top)){
         
         if(!visit[num]){
            visit[num] = true;
            q.add(num);
         }
        }
      }


     }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        

        int n = rooms.size();

        boolean visited[] =  new boolean[n];
        bfs(0 , rooms , visited , n );



        for(boolean flag  : visited){

            if(!flag) return  flag;
        }

        return true;

            }
}