class Solution {
    public int findLucky(int[] arr) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int a : arr){
            hm.put(a, hm.getOrDefault(a, 0) + 1);
        }
        ArrayList<Integer> al = new ArrayList<>();
        for(int a : hm.keySet()){
            if(a == hm.get(a)) al.add(a);
        }
        if(al.size() > 0) return Collections.max(al);
        return -1;
    }
}