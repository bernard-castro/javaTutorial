package com.algoexpert.easy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
Tournament Winner

There's an algorithms tournament taking place in which teams of programmers compete
against each other to solve algorithmic problems as fart as possible. Teams compete in
a round-robin, where each team faces off against all other teams. Only two teams compete
against each other team at a time, and for each competition, one team is designated the
home team, while the other team is the away team. In each competition there's always one
winner and one laser; there are no ties. A team receives 3 points if it wins and 0 points
if it lases. The winner of the tournament is the team that receives the most amount of
points.

Given an array of pairs representing the teams that have competed against each other and
an array containing the results of each competition, write a function that returns the
winner of the tournament The input arrays are named competitions and results,
respectively. The competitions array has elements in the form of [homeTeam, awayTeam],
where each team is a string of at most 30 characters representing the name of the team.
The results array contains information about the winner of each corresponding competition
in the competitions array. Specifically, results[i] denotes the winner of competitions[i],
where a 1 in the results array means that the home team in the corresponding competition
won and a 0 means that the away team won.

It's guaranteed that exactly one team will win the tournament and that each team will
compete against all other teams exactly once. It's also guaranteed that the tournament
will always have at least two teams.

Sample Input:
competition = [
["HTML", "C#"],
["C#", "Python"],
["Python", "HTML"]
]

results [0, 0, 1]


Sample Output:

"Phyton"

// C# beats HTML, Phyton beats C#, Python beats HTML
// HTML - 0 points
// C# - 3 points
// Python - 6 points
 */
public class TournamentWinner {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> competitions = new ArrayList<>();
        competitions.add(new ArrayList<>(List.of("HTML", "C#")));
        competitions.add(new ArrayList<>(List.of("C#", "Python")));
        competitions.add(new ArrayList<>(List.of("Python", "HTML")));

        ArrayList<Integer> results = new ArrayList<>(List.of(0, 0, 1));

        System.out.println("Winner: " + new TournamentWinner().tournamentWinner(competitions, results));
    }

    public String tournamentWinner(
            ArrayList<ArrayList<String>> competitions, ArrayList<Integer> results
    ) {
        String winner = "";
        Map<String, Integer> scoreMap = new HashMap<>();
        int maxScore = 0;
        for (int i = 0; i < competitions.size(); i++) {
            ArrayList<String> competition = competitions.get(i);
            String teamName = results.get(i) == 1 ? teamName = competition.get(0) : competition.get(1);
            scoreMap.putIfAbsent(teamName, 0);
            int newScore = scoreMap.get(teamName) + 3;
            scoreMap.replace(teamName, newScore);
            if (maxScore < newScore) {
                maxScore = newScore;
                winner = teamName;
            }
        }

        return winner;
    }
}
