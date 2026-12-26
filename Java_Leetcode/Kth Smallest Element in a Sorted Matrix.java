class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(k, Collections.reverseOrder());
        int index = 0;
        int n =matrix.length;
        int m=matrix[0].length;
        int []nums= new int[n*m];
        for (int[] arr : matrix) {
            for (int a : arr) {
                nums[index++] = a;
            }
        }
 for(int num : nums){
    if(pq.size()<k){
        pq.add(num);
    }else if(pq.peek()>num){
        pq.poll();
        pq.add(num);
    }
 }
 return pq.peek();
    }
}
