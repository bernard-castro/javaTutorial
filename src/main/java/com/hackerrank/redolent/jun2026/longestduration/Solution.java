package com.hackerrank.redolent.jun2026.longestduration;

import java.io.*;

public class Solution {

    static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));
        String organizer = bufferedReader.readLine();
        String genre = bufferedReader.readLine();
        String result = Result.longestDuration(organizer, genre);
        bufferedWriter.write(result);
        bufferedWriter.newLine();
        bufferedReader.close();
        bufferedWriter.close();
    }

}