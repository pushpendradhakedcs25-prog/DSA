class Solution {
    public int calculateScore(int a, int b) {
        String s1= Integer.toBinaryString(a);
        String s2=Integer.toBinaryString(b);
        int count1=0, count2=0; 
        for(char ch1 : s1.toCharArray())   if(ch1=='1')count1++;
        for(char ch2 : s2.toCharArray()) if(ch2=='1')count2++;
        return (count1>=count2) ?count1*count2 : count2/count1;

    }
}
