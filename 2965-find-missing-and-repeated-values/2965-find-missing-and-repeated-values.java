class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int n = rows * cols;

        int[] count = new int[n + 1];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                count[grid[i][j]]++;
            }
        }

        int repeating = -1;
        int missing = -1;

        for (int num = 1; num <= n; num++) {
            if (count[num] == 2) {
                repeating = num;
            } else if (count[num] == 0) {
                missing = num;
            }
        }

        return new int[]{repeating, missing};
    }
}