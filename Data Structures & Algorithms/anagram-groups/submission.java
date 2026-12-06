class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<List<Integer>, List<String>> groupedAnagrams = new HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            List<Integer> letterCount = getLetterCount(strs[i]);
            List<String> group = groupedAnagrams.get(letterCount);
            if (group == null) {
                List<String> newGroup = new ArrayList();
                newGroup.add(strs[i]);
                groupedAnagrams.put(letterCount, newGroup);
            } else {
                group.add(strs[i]);
            }
        }
        return new ArrayList<>(groupedAnagrams.values());
    }

    private List<Integer> getLetterCount(String s) {
        List<Integer> letterCount = new ArrayList<>(Collections.nCopies(26, 0));
        for (char ch : s.toCharArray()) {
            int index = ch - 'a';
            letterCount.set(index, letterCount.get(index) + 1);
        }
        return letterCount;
    }
}
