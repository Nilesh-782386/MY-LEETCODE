class Solution {
    public String resultingString(String s) {

        StringBuilder sb = new StringBuilder("");

        Stack<Character>st = new Stack<>();


        for(int  i = 0;i<s.length();i++){

         char ch = s.charAt(i);
       

         if(st.isEmpty()){

            st.add(ch);
         }else{
        int curr = (int)(ch);
        int top = (int)(st.peek());

         if(Math.abs(top-curr) == 1 || Math.abs(top-curr) == 25 ){
         st.pop(); 
         }else{
            st.push(ch);
         }
         }

        }

        if(st.isEmpty()) return "";

        while(!st.isEmpty()){

        char ch = st.pop();

        sb.append(ch);
        }
        sb.reverse();

        return sb.toString();

        
        
    }
}