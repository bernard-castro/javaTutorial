package com.java.review;

import java.util.ArrayList;
import java.util.List;

/*
 * Minimum cost path from[0,0] to [N,M]
 */
public class MinCostPath {
    public static void main(String[] args) {
        List<List<Integer>> grid = new ArrayList<>();
        grid.add(List.of(2));
        grid.add(List.of(2));
        grid.add(List.of(42, 93));
        grid.add(List.of(7, 14));
        System.out.println("findMinCost: " + new MinCostPath().findMinCostPath(grid));
    }

    int N;
    int M;

    public int findMinCostPath(List<List<Integer>> grid) {
        if (null == grid || grid.isEmpty()) return 0;

        N = grid.size();
        M = grid.get(grid.size() - 1).size();

        return findMinCostPathRecurse(grid, 0, 0);
    }

    public int findMinCostPathRecurse(List<List<Integer>> grid, int rowIdxX, int colIdxY) {
        // If indices are out of bounds, return a large value
        if (rowIdxX >= N) {
            return Integer.MAX_VALUE;
        }

        int currColSize = grid.get(rowIdxX).size();

        // If indices are out of bounds, return a large value
        if (colIdxY >= currColSize) {
            return Integer.MAX_VALUE;
        }

        // Base case: bottom cell
        if (rowIdxX == N - 1 && colIdxY == M - 1) {
            return grid.get(rowIdxX).get(colIdxY);
        }

        // Recursively calculate minimum cost from all possible paths
        int right = findMinCostPathRecurse(grid, rowIdxX, colIdxY + 1);
        int down = findMinCostPathRecurse(grid, rowIdxX + 1, colIdxY);
        int diag = findMinCostPathRecurse(grid, rowIdxX + 1, colIdxY + 1);

        int best = Math.min(right, Math.min(down, diag));

        return best + grid.get(rowIdxX).get(colIdxY);
    }

    public static int findMinCostWeb(int[][] cost, int x, int y) {
        int n = cost.length;
        int m = cost[0].length;

        // If indices are out of bounds, return a large value
        if (x >= n || y >= m) return Integer.MAX_VALUE;

        // Base case: bottom cell
        if (x == n - 1 && y == m - 1) return cost[x][y];

        // Recursively calculate minimum cost from all possible paths
        int right = findMinCostWeb(cost, x, y + 1);
        int down = findMinCostWeb(cost, x + 1, y);
        int diag = findMinCostWeb(cost, x + 1, y + 1);

        int best = Math.min(right, Math.min(down, diag));

        return cost[x][y] + best;
    }

}
