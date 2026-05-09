class Solution {
    public int[][] rotateGrid(int[][] grid, int k) {
        for (int i = 0; i < Math.min(grid.length, grid[0].length) / 2; i++) {
            rotateLevel(grid, k, i);
        }

        return grid;
    }

    void rotateLevel(int[][] grid, int k, int level) {
        int m = grid.length - level * 2;
        int n = grid[0].length - level * 2;
        int p = m * 2 + n * 2 - 4;
        k %= p;
        int[] per = new int[p];
        int[] pos = {level, level};
        int i = 0;
        while (pos[1] < grid[0].length - level) {
            per[i++] = grid[pos[0]][pos[1]];
            pos[1]++;
        }
        pos[1]--;
        pos[0]++;
        while (pos[0] < grid.length - level) {
            per[i++] = grid[pos[0]][pos[1]];
            pos[0]++;
        }
        pos[0]--;
        pos[1]--;
        while (pos[1] >= level) {
            per[i++] = grid[pos[0]][pos[1]];
            pos[1]--;
        }
        pos[1]++;
        pos[0]--;

        while (i < p && pos[0] >= level) {
            per[i++] = grid[pos[0]][pos[1]];
            pos[0]--;
        }

        int[] newPer = new int[p];
        for (int j = 0; j < p; j++) {
            newPer[j] = j + k < p ? per[j + k] : per[(j + k) % p];
        }

        pos[0] = level;
        pos[1] = level;
        i = 0;
        while (pos[1] < grid[0].length - level) {
            grid[pos[0]][pos[1]] = newPer[i++];
            pos[1]++;
        }
        pos[1]--;
        pos[0]++;
        while (pos[0] < grid.length - level) {
            grid[pos[0]][pos[1]] = newPer[i++];
            pos[0]++;
        }
        pos[0]--;
        pos[1]--;
        while (pos[1] >= level) {
            grid[pos[0]][pos[1]] = newPer[i++];
            pos[1]--;
        }
        pos[1]++;
        pos[0]--;

        while (i < p && pos[0] >= level) {
            grid[pos[0]][pos[1]] = newPer[i++];
            pos[0]--;
        }

    }
}