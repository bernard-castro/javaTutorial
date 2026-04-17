package com.others.maze.youtube.leoono;

import java.util.List;

public class DepthFirst {

    public static boolean searchPath(int[][] maze, int x, int y, List<Integer> path) {

        // if target node is reached
        if (maze[y][x] == 9) {
            path.add(x);
            path.add(y);
            return true;
        }

        // if not yet visited, mark it as visited
        if (maze[y][x] == 0) {
            maze[y][x] = 2;

            // visit neighbors
            int dx = -1;
            int dy = 0;
            if (searchPath(maze, x + dx, y + dy, path)) {
                path.add(x);
                path.add(y);
                return true;
            }

            dx = 1;
            dy = 0;
            if (searchPath(maze, x + dx, y + dy, path)) {
                path.add(x);
                path.add(y);
                return true;
            }

            dx = 0;
            dy = -1;
            if (searchPath(maze, x + dx, y + dy, path)) {
                path.add(x);
                path.add(y);
                return true;
            }

            dx = 0;
            dy = 1;
            if (searchPath(maze, x + dx, y + dy, path)) {
                path.add(x);
                path.add(y);
                return true;
            }

        }

        return false;
    }
}
