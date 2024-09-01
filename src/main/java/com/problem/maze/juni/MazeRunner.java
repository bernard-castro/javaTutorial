package com.problem.maze.juni;

import java.util.Scanner;

public class MazeRunner {
    public static void main(String[] args) {
        /*
        "**** I"
        "     *"
        " * * *"
        "O***  "
        "******" 
        "**** I\n     *\n * * *\nO***  \n******"
        {'*', '*', '*', '*', ' ', 'I'},
        {' ', ' ', ' ', ' ', ' ', '*'},
        {' ', '*', ' ', '*', ' ', '*'},
        {'O', '*', '*', '*', ' ', ' '},
        {'*', '*', '*', '*', '*', '*'}
         */
        Scanner console = new Scanner(System.in);
        System.out.println("How wide is your maze?");
        int width = Integer.parseInt(console.nextLine());

        System.out.println("How tall is your maze?");
        int height = Integer.parseInt(console.nextLine());

        System.out.println("width: " + width);
        System.out.println("height: " + height);
        char[][] maze = new char[height][width];
        System.out.println("Please enter your maze. Use '*' for walls, ' ' for open space, "
                + "'I' for the start and 'O' for the end. Please no dead ends, and only one solution.");

        for (int h = 0; h < height; h++) {
            String line = console.nextLine();
            System.out.println("line: '" + line + "'");
            for (int w = 0; w < width; w++) {
                maze[h][w] = line.charAt(w);
            }
        }
        System.out.println("Solution: " + solveMaze(maze, width, height));
    }

    private static String solveMaze(char[][] maze, int width, int height) {
        int startX = -1;
        int startY = -1;
        outerloop:
        for (int h = 0; h < height; h++) {
            for (int w = 0; w < width; w++) {
                if (maze[h][w] == 'I') {
                    startY = h;
                    startX = w;
                    break outerloop;
                }
            }
        }
        if (startY == -1 || startX == -1) {
            return "no solution";
        }
        int currentX = startX;
        int currentY = startY;
        String path = "";
        while (maze[currentY][currentX] != 'O') {
            if (currentY + 1 < height && maze[currentY + 1][currentX] != '*') {
                path += 'D';
                currentY += 1;
            } else if (currentX + 1 < width && maze[currentY][currentX + 1] != '*') {
                path += 'R';
                currentX += 1;
            } else if (currentY - 1 >= 0 && maze[currentY - 1][currentX] != '*') {
                path += 'U';
                currentY -= 1;
            } else if (currentX - 1 >= 0 && maze[currentY][currentX - 1] != '*') {
                path += 'L';
                currentX -= 1;
            } else {
                System.out.println("Could not solve the maze. Maybe a dead end.");
                return "no solution";
            }
        }
        return path;
    }

}
