import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Candidate> list = new ArrayList<>();

        list.add(new Candidate("Amit", "BJP", "C1", 550));
        list.add(new Candidate("Rahul", "Congress", "C1", 450));
        list.add(new Candidate("Sonia", "Congress", "C2", 400));

        ElectionService service = new ElectionService(list);

        String pm = service.findPM();

        System.out.println("PM is: " + pm);
    }
}