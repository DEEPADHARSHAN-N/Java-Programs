
import java.util.*;

public class Leaderboard{

    public static void rankPlayers(String[] players, int[] scores) {

        // Create index array
        Integer[] index = new Integer[players.length];

        for (int i = 0; i < index.length; i++) {
            index[i] = i;
        }

        // Sort indexes using score and player name
        Arrays.sort(index, (a, b) -> {

            // First condition: Higher score comes first
            if (scores[a] != scores[b]) {
                return Integer.compare(scores[b], scores[a]);
            }

            // Second condition: Alphabetical order
            return players[a].compareToIgnoreCase(players[b]);
        });

        // Create sorted player array
        String[] sortedPlayers = new String[players.length];

        for (int i = 0; i < index.length; i++) {
            sortedPlayers[i] = players[index[i]];
        }

        // Copy sorted players into original array
        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
    }

    public static void main(String[] args) {

        String[] players = {"Deepak", "arun", "Bala", "charan"};
        int[] scores = {90, 95, 90, 95};

        rankPlayers(players, scores);

        for (int i = 0; i < players.length; i++) {
            System.out.println(players[i] + " " + scores[getOriginalIndex(players[i])]);
        }
    }

    // Example helper for demonstration only
    static int getOriginalIndex(String player) {
        if (player.equals("Deepak")) return 0;
        if (player.equals("arun")) return 1;
        if (player.equals("Bala")) return 2;
        return 3;
    }
}
