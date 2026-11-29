class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<List<Integer>, List<String>> groupedAnagrams = new HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            List<Integer> l = letterCount(strs[i]);
            List<String> group = groupedAnagrams.get(l);
            if (group == null) {
                List<String> newGroup = new ArrayList();
                newGroup.add(strs[i]);
                groupedAnagrams.put(l, newGroup);
            } else {
                group.add(strs[i]);
            }
        }
        return new ArrayList<>(groupedAnagrams.values());
    }

    private List<Integer> letterCount(String s) {
        List<Integer> letterCount = new ArrayList<>(Collections.nCopies(26, 0));
        for (char ch : s.toCharArray()) {
            int index = ch - 'a';
            letterCount.set(index, letterCount.get(index) + 1);
        }
        return letterCount;
    }
}
