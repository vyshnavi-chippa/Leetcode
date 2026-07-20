class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        List<List<Integer>> al=new ArrayList<>();
        int[][] ans = new int[grid.length][grid[0].length];

int mul = (k / grid[0].length) % grid.length;
int rem = k % grid[0].length;

for (int i = 0; i < grid.length; i++) {
    for (int j = 0; j < grid[0].length; j++) {

        ans[mul][rem] = grid[i][j];

        // Move to the next destination
        rem++;

        if (rem == grid[0].length) {
            rem = 0;
            mul++;
        }

        if (mul == grid.length) {
            mul = 0;
        }
    }
}
       for (int i = 0; i < grid.length; i++) {
    List<Integer> row = new ArrayList<>();
    for (int j = 0; j < grid[0].length; j++) {
        row.add(ans[i][j]);
    }
    al.add(row);
}
        return al;

    }
}