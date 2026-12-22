class Solution {
    public boolean isBipartite(int[][] graph) {


        ArrayList<ArrayList<Integer>>adj = new ArrayList<>();

        
    int n = graph.length;

    for( int i = 0;i<n;i++)adj.add( new ArrayList<>());

    int  color[] = new int[n];

    Arrays.fill(color , -1);

    Queue<Integer>q = new LinkedList<>();

      for(int i = 0;i<n;i++){
      for( int num : graph[i]){
        
      adj.get(i).add(num);
    //   adj.get(num).add(i);
        }
     }

       boolean visit[]   =  new boolean[n];


  for(int i = 0;i<n;i++){
     
     if(!visit[i]){
     q.add(i);
     color[0] = 0;
   

     visit[i] = true;

     while(!q.isEmpty()){ 
     int curr = q.poll();
     visit[curr] = true;
    for( int num  : adj.get(curr)){

    if(color[num] == color[curr]) return false; 
     

     if(!visit[num]){
     if(color[curr] == 0){
        color[num] = 1;
        q.add(num);
     }
      if(color[curr] == 1){
        color[num] = 0;
         q.add(num);
     }

     }
    }
     }

  }
  }
     return  true;



    }
}