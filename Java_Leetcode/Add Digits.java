class Solution {
    public int addDigits(int num) {
        if(num==0){
            return 0;
        }
        int sum =num%10 + addDigits(num/10);
        if(sum<=9){
            return sum;
        }else{
           return  addDigits(sum);
        }
    }
}
