class Solution {
    static int gcd(int m, int n){
        while(n != 0){
            int temp = n;
            n = m % n;
            m = temp;
        }
        return m;
    }
    public int findGCD(int[] nums) {
    int min = nums[0];
    int max = nums[0];

    for (int num : nums) {
        if (num < min) min = num;
        if (num > max) max = num;
    }

    return gcd(min, max);
}
}