class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int a : arr) {
            hm.put(a, hm.getOrDefault(a, 0) + 1);
        }
        Set<Integer> seen = new HashSet<>();
        for (int val : hm.values()) {
            if (!seen.add(val)) {
                return false;
            }
        }
        return true;
    }
}