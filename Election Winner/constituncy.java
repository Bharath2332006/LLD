import java.util.*;

class Constituency {
    String name;
    List<Candidate> candidates;

    public Constituency(String name) {
        this.name = name;
        this.candidates = new ArrayList<>();
    }

    public void addCandidate(Candidate c) {
        candidates.add(c);
    }

    public int getTotalVotes() {
        int total = 0;
        for (Candidate c : candidates) {
            total += c.votes;
        }
        return total;
    }

    public Candidate getWinner() {
        Candidate winner = null;
        int maxVotes = 0;
        boolean tie = false;

        for (Candidate c : candidates) {
            if (c.votes > maxVotes) {
                maxVotes = c.votes;
                winner = c;
                tie = false;
            } else if (c.votes == maxVotes) {
                tie = true;
            }
        }
        return tie ? null : winner;
    }
}