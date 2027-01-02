class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> hs = new HashSet<>();
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)) hs.add(ch - '0');
        }
        int firstMax = -1;
        int secondMax = -1;

        for (int num : hs) {
            if (num > firstMax) {
                secondMax = firstMax;
                firstMax = num;
            } else if (num > secondMax) {
                secondMax = num;
            }
        }
        return secondMax;
    }
}