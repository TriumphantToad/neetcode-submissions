class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<List<Integer>, List<String>> groupedAnagrams = new HashMap<>();
        for (int i = 0; i < strs.length; i++) {
            List<Integer> l = Arrays.stream(letterCount(strs[i]))
                .boxed()
                .collect(Collectors.toList());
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

    private boolean areAnagrams(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }

        int[] s1LetterCount = letterCount(s1);
        int[] s2LetterCount = letterCount(s2);

        if (Arrays.equals(s1LetterCount, s2LetterCount)) {
            return true;
        } else {
            return false;
        }
    }

    private int[] letterCount(String s) {
        int[] letterCount = new int[26];
        for (char ch : s.toCharArray()) {
            int index = ch - 'a';
            letterCount[index]++;
        }
        return letterCount;
    }
}
