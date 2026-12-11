class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        HashMap<Character, Integer> mp = new HashMap<>();
        int count = 0;
        for (int i = 0; i < jewels.length(); i++) {
            mp.put(jewels.charAt(i), 0);
        }
        for (int i = 0; i < stones.length(); i++) {
            if (mp.containsKey(stones.charAt(i))) {
                mp.put(stones.charAt(i), mp.getOrDefault(stones.charAt(i), 0) + 1);
            }
        }
        for (Map.Entry<Character, Integer> entry : mp.entrySet()) {
            count += entry.getValue();
        }
        return count;
    }
}