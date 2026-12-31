class Solution {
    public int findCenter(int[][] edges) {
        int a;
        if(edges[0][0]==edges[1][0])   a=edges[0][0];
          else if(edges[0][1]==edges[1][1])  a=edges[0][1];
          else if(edges[0][1]==edges[1][0])  a=edges[0][1];
           else   a=edges[0][0];

        return a;
    }
}
