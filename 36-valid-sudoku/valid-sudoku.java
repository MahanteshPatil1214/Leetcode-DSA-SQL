class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[] rows = new int[9];
        int[] cols = new int[9];
        int[] boxes = new int[9];

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char val = board[r][c];
                if (val == '.') {
                    continue;
                }

                int num = val - '1'; // Map '1'-'9' to 0-8
                int mask = 1 << num;
                int boxIndex = (r / 3) * 3 + (c / 3);

                // Check if the number has already been seen in the row, column, or 3x3 box
                if ((rows[r] & mask) != 0 || (cols[c] & mask) != 0 || (boxes[boxIndex] & mask) != 0) {
                    return false;
                }

                // Mark the number as seen
                rows[r] |= mask;
                cols[c] |= mask;
                boxes[boxIndex] |= mask;
            }
        }

        return true;
    }
}
