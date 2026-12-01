class Solution {


    int find( int parent[] ,int x){

        if(parent[x] == x) return x;


        return parent[x] = find(parent , parent[x]);
    }

    int KSK(int graph[][] , int V){

    
    Arrays.sort(graph , ( a , b)->Integer.compare(a[2] , b[2]));

    int tot = 0 , count =0;
    int parent[] =  new int[V];

    for( int i = 0;i< V;i++){
        parent[i] = i;
    }

    
    for(int  i = 0;i<graph.length;i++){

        int u =     graph[i][0];
        int v =     graph[i][1];
        int cost =  graph[i][2];


        
        int pu = find(parent  , u);
        int pv = find(parent  , v);
       
       if( pu != pv){

        parent[pu] = pv;

       tot += cost;
       count++;

       if( count == V-1) break ;
       }
    }

    return tot;



    }
    public int minCostConnectPoints(int[][] points) {
    

    int n  = points.length;
    int len = (n*(n-1))/2;
    int graph[][] = new int[len][3];

     
     int idx =  0;

     for( int i = 0;i<n;i++){
     for( int j = i+1;j<n;j++){

      int x1 = points[i][0];
      int x2 = points[i][1];
      int y1 = points[j][0];
      int y2 = points[j][1];

      int dist = Math.abs(y1-x1)+Math.abs(y2-x2);

      graph[idx][0] = i;
      graph[idx][1] = j;
      graph[idx][2] = dist;
      idx++;

        }
    


        }

    return KSK(graph  , n ); 

     }
    }