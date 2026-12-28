class Solution {
    public String toGoatLatin(String sentence) {
        String res = "";
        String[] strs = sentence.split(" ");
        int n = strs.length;
        for(int i = 0; i < n; i++){
            String str = strs[i];
            char ch = str.charAt(0);
            if(isVowel(ch)){
                res += str;
                
            }
            else{
                res += str.substring(1);
                res += ch;
            }
            res += "ma";
            res += "a".repeat(i+1);
            res += " ";
        }
        return res.trim();
    }

    public static boolean isVowel(char ch) {
        ch = Character.toLowerCase(ch);
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }
}