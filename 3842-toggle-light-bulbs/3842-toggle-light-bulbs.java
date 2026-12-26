class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int light : bulbs) {
            if (map.containsKey(light)) {
                map.put(light, map.get(light) + 1);
            } else {
                map.put(light, 1);
            }
        }

        List<Integer> ans = new ArrayList<>();

        for (int light : map.keySet()) {
            if (map.get(light) % 2 != 0) {
                ans.add(light);
            }
        }

        Collections.sort(ans);
        return ans;
    }
}