class Solution {
    public String reformat(String s) {
        String res = "";
        Stack<Character> digit = new Stack<>();
        Stack<Character> alpha = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)) digit.push(ch);
            else alpha.push(ch);
        }
        if (Math.abs(digit.size() - alpha.size()) > 1) return "";
        int i = (digit.size() >= alpha.size()) ? 1 : 2;
        while(!digit.isEmpty() || !alpha.isEmpty()){
            if(i%2 == 0) res += alpha.pop();
            else res += digit.pop();
            i++;
        }
        return res;
    }
}