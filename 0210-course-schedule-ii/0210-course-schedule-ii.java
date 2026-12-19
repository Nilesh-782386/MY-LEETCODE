class Solution {
    public int[] findOrder(int numCourses, int[][] arr) {

      

    ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
     
    ArrayList<Integer>a   = new ArrayList<>();
  
    for(int i = 0;i<numCourses;i++ ) adj.add(new ArrayList<>());

    for( int i = 0;i<arr.length;i++ ){
    int a1 = arr[i][0];
    int b1 = arr[i][1];
    adj.get(b1).add(a1);
    }

     int n = adj.size();
     
    int eng[] = new int[n];

    for( int i = 0;i<n;i++){
     
     for( int k : adj.get(i)){
        eng[k]++;
     }
        
    }
    
    
    Queue<Integer>q = new LinkedList<>();

    
    for( int i = 0;i<n;i++){


    if(eng[i] == 0)q.add(i);
    }

    
    
     while(!q.isEmpty()){
         
         int top = q.poll();
         
         a.add(top);
         
         for(int  num : adj.get(top)){
             
         eng[num]--;
         
         if(eng[num] == 0)q.add(num);
         }
     }


     if(a.size() == 0 || a.size() != numCourses  ) return new int[]{};

     int ans[] = new int[a.size()];

     for( int i = 0;i<a.size();i++){
        ans[i] = a.get(i);
     } 

     return ans;
    }
}