class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[][] numsWithIndices = new int[nums.length][2];
        for (int i = 0; i < nums.length; i++) {
            numsWithIndices[i] = new int[]{nums[i], i};
        }
        Arrays.sort(numsWithIndices, Comparator.comparingInt(n -> n[0]));
        int i = 0;
        int j = numsWithIndices.length - 1;
        while(i < j) {
            int sum = numsWithIndices[i][0] + numsWithIndices[j][0];
            if (sum == target) {
                int[] result = new int[]{ numsWithIndices[i][1], numsWithIndices[j][1] };
                Arrays.sort(result);
                return result;
            } else if (sum < target) {
                i++;
            } else {
                j--;
            }
        }
        return new int[0];
    }
}
