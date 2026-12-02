class Solution {
    public int[] dailyTemperatures(int[] temp) {

        // Monotonic Stack method 
        Stack<Integer> stack = new Stack<>();
        int [] ans = new int [temp.length];
        for(int i=0; i<temp.length; i++){
            
            while(!stack.isEmpty()&& temp[i]>temp[stack.peek()]){
                   int p=stack.pop();
                   ans[p]=i-p;
            }
            stack.push(i);
        }
        return ans;
    }
}
