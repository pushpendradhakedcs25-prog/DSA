class Solution {
    public int calPoints(String[] operations) {
         Stack<Integer> st=new Stack<>();
         for(String s:operations){
            if(s.equals("C")){
                st.pop();
            }else if(s.equals("D")){
                int a=st.peek();
                st.push(a+a);
            }else if(s.equals("+")){
                int s1=st.pop();
                int s2=st.peek()+s1;
                st.push(s1);
                st.push(s2);
            }else{
                st.push(Integer.parseInt(s));
            }
         }
         int ans =0;
         while(!st.isEmpty()){
            ans+=st.pop();
         }

         return ans;
}
}
