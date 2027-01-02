class Solution {
    public List<List<Integer>> threeSum(int[] arr) {

        Arrays.sort(arr);

    List<List<Integer>>aa = new ArrayList<>();
   int n = arr.length;


    for(int i = 0;i<n;i++){
    
    if( i != 0 && arr[i] == arr[i-1]) continue;
    int  k = i+1;
    int  j = n-1;

    while(k < j  ){
    
    
    int n1 = arr[i];
    int n2 = arr[j];
    int n3 = arr[k];

    int sum = n1+n2+n3;
    if(sum == 0){
    ArrayList<Integer>a = new ArrayList<>();
    a.add(n1);
    a.add(n2);
    a.add(n3);
    aa.add(a);
    j--;
    }

    if(sum > 0){
      j--;
      while(k < j && arr[j+1] == arr[j])j--;
    }else{
        k++;
     while(k < j && arr[k] == arr[k-1])k++;
    }
    }
    }



return aa;  
    }
}