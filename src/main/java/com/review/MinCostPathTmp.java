package com.review;

import java.util.ArrayList;
import java.util.List;

public class MinCostPathTmp {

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

    private static int findMinCostPath(List<List<Integer>> grid) {
        if (grid == null || grid.isEmpty()) {
            return 0;
        }

        N = grid.size();
        M = grid.get(N - 1).size();

        return minCostPathRecurse(grid, 0, 0);
    }

    private static int minCostPathRecurse(List<List<Integer>> grid, int rowIdxN, int colIdxM) {
        if (rowIdxN >= N) return Integer.MAX_VALUE;
        if (colIdxM >= grid.get(rowIdxN).size()) return Integer.MAX_VALUE;
        if (rowIdxN == N - 1 && colIdxM == M - 1) return grid.get(rowIdxN).get(colIdxM);

        int right = minCostPathRecurse(grid, rowIdxN, colIdxM + 1);
        int down = minCostPathRecurse(grid, rowIdxN + 1, colIdxM);
        int diag = minCostPathRecurse(grid, rowIdxN + 1, colIdxM + 1);

        int min = Math.min(right, Math.min(down, diag));
        return grid.get(rowIdxN).get(colIdxM) + min;
    }


}
