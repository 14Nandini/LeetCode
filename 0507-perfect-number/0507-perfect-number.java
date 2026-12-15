class Solution {
    public boolean checkPerfectNumber(int num) {
        if (num <= 1) return false;
        int sum = 0;
        for(int i=1;i*i<=num;i++){
            if(num%i==0){
                if(num/i!=num && num/i!=i){
                    sum = sum+i+num/i;
                }
                else
                    sum = sum+i;
                
            }
        }
        if(sum == num)
            return true;
        else
            return false;
    }
}