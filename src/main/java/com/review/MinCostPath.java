package com.review;

import java.util.ArrayList;
import java.util.List;

/*
 * Minimum cost path from[0,0] to [N,M]
 */
public class MinCostPath {

    static int N;
    static int M;

    static void main(String[] args) {
        List<List<Integer>> grid = new ArrayList<>();
        grid.add(List.of(2));
        grid.add(List.of(2));
        grid.add(List.of(42, 93));
        grid.add(List.of(7, 14));
        System.out.println("findMinCost: " + findMinCostPath(grid));
    }

    public static int findMinCostPath(List<List<Integer>> grid) {
        if (null == grid || grid.isEmpty()) return 0;

        N = grid.size(); // row size
        M = grid.get(grid.size() - 1).size(); // column size of last row

        return findMinCostPathRecurse(grid, 0, 0);
    }

    public static int findMinCostPathRecurse(List<List<Integer>> grid, int rowIdxN, int colIdxM) {
        // If indices are out of bounds, return a large value
        if (rowIdxN >= N) return Integer.MAX_VALUE;
        if (colIdxM >= grid.get(rowIdxN).size()) return Integer.MAX_VALUE;

        // Base case: bottom cell
        if (rowIdxN == N - 1 && colIdxM == M - 1) {
            return grid.get(rowIdxN).get(colIdxM);
        }

        // Recursively calculate minimum cost from all possible paths
        int right = findMinCostPathRecurse(grid, rowIdxN, colIdxM + 1);
        int down = findMinCostPathRecurse(grid, rowIdxN + 1, colIdxM);
        int diag = findMinCostPathRecurse(grid, rowIdxN + 1, colIdxM + 1);

        int best = Math.min(right, Math.min(down, diag));

        return best + grid.get(rowIdxN).get(colIdxM);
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
