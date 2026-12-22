class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int index = 0; index < s.length(); index++) {
            map.put(s.charAt(index), map.getOrDefault(s.charAt(index), 0) + 1);
        }
        if(map.size() <= k) return 0;
        int ans = 0;
        int size = map.size();
        ArrayList<Integer> values = new ArrayList<>(map.values());
        Collections.sort(values);
        int index = 0;
        while(size > k) {
            ans += values.get(index);
            index++;
            size--;
        }

        return ans;
    }
}