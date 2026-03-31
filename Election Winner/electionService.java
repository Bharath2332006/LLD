import java.util.*;

class ElectionService {

    List<Candidate> allCandidates;
    Map<String, Constituency> constituencyMap;
    Map<String, PartyResult> partyMap;

    public ElectionService(List<Candidate> candidates) {
        this.allCandidates = candidates;
        this.constituencyMap = new HashMap<>();
        this.partyMap = new HashMap<>();
        preprocess();
    }

    private void preprocess() {
        for (Candidate c : allCandidates) {
            constituencyMap.putIfAbsent(c.constituency, new Constituency(c.constituency));
            constituencyMap.get(c.constituency).addCandidate(c);

            partyMap.putIfAbsent(c.party, new PartyResult(c.party));
            partyMap.get(c.party).totalVotes += c.votes;
        }
    }

    public void calculateSeats() {
        for (Constituency cons : constituencyMap.values()) {
            Candidate winner = cons.getWinner();
            if (winner != null) {
                partyMap.get(winner.party).seatsWon++;
            }
        }
    }

    public String findPM() {
        calculateSeats();

        int maxSeats = 0;
        List<String> topParties = new ArrayList<>();

        for (PartyResult p : partyMap.values()) {
            if (p.seatsWon > maxSeats) {
                maxSeats = p.seatsWon;
                topParties.clear();
                topParties.add(p.party);
            } else if (p.seatsWon == maxSeats) {
                topParties.add(p.party);
            }
        }

        Candidate best = null;
        double bestPercent = 0;

        for (Candidate c : allCandidates) {
            if (!topParties.contains(c.party)) continue;

            double percent = getVotePercentage(c);

            if (percent > bestPercent) {
                bestPercent = percent;
                best = c;
            }
        }

        return best.name;
    }

    private double getVotePercentage(Candidate c) {
        Constituency cons = constituencyMap.get(c.constituency);
        int total = cons.getTotalVotes();
        return (c.votes * 100.0) / total;
    }
}