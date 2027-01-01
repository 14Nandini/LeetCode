class Solution {
    public boolean checkIfExist(int[] arr) {
        HashSet<Integer> hs = new HashSet<>();
        for(int a : arr){
            if((a % 2 == 0 && hs.contains(a/2)) || hs.contains(a * 2)) 
                return true;
            hs.add(a);
        }
        return false;
    }
}