class Solution {

    void bfs(int i ,  boolean visit[] , int arr[][]){
     int n = arr.length; 

     visit[i] = true;

     Queue<Integer>q  = new LinkedList<>();
     q.add(i);
     while(!q.isEmpty()){

     int  k = q.poll();

     for( int  j = 0;j<n;j++){
        if(!visit[j] && arr[k][j] == 1){
            visit[j] = true;
            q.add(j);
        }
     }
     }

    }

    public int findCircleNum(int[][] arr) {

     int n = arr.length;
     boolean isVisited[] = new boolean[n];
    int count = 0;

    for(int i = 0;i<n;i++){
        if(!isVisited[i]){
    bfs(i ,isVisited , arr );
    count++;
        }
    }

    return  count;
    }

    
}