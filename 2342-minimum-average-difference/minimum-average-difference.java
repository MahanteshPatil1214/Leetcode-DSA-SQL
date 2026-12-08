class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int x : nums) {
            total += x;
        }

        long left = 0;
        long bestDiff = Long.MAX_VALUE;
        int bestIdx = 0;

        for (int i = 0; i < n; i++) {
            left += nums[i];
            long leftAvg = left / (i + 1);
            int rightCount = n - i - 1;
            long rightAvg = rightCount == 0 ? 0 : (total - left) / rightCount;

            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < bestDiff) { // strict < keeps the smallest index
                bestDiff = diff;
                bestIdx = i;
            }
        }

        return bestIdx;
    }
}