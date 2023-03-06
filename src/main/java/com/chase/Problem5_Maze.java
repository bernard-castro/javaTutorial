package com.chase;

public class Problem5_Maze {

    //X = A Wall
    //S = Starting Position
    //E = Finish Line
    static char[][] theMaze =  {{'X', 'X', 'X', 'X', 'X', 'X'},
                                {'X', 'X', 'X', 'X', '0', 'S'},
                                {'0', '0', '0', '0', '0', 'X'},
                                {'0', 'X', '0', 'X', '0', 'X'},
                                {'E', 'X', 'X', 'X', '0', '0'},
                                {'X', 'X', 'X', 'X', 'X', 'X'}};

    //INSTRUCTIONS: Write a program which starts at position S and navigates to position E.  Program must work
    //              for any maze.  Output the path from the starting node to the final node to the command line.

    public void navigateTheMaze() {

        int sRow = 0;
        int sCol = 0;
        int eRow = 0;
        int eCol = 0;
        for (int r = 0; r < theMaze.length; r++) {
            for (int c = 0; c < theMaze[r].length; c++) {
                if (theMaze[r][c] == 'S') {
                    sRow = r;
                    sCol = c;
                }
                if (theMaze[r][c] == 'E') {
                    eRow = r;
                    eCol = c;
                }
            }
        }
        // we found the coordinates for start and end points
        
    }

}