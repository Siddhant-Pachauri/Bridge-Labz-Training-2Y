import java.util.*;

class Participant<T> {
    T rollNumber;
    String name, branch;
    Participant(T rollNumber, String name, String branch) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.branch = branch;
    }
    public String toString() {
        return rollNumber + " - " + name + " (" + branch + ")";
    }
}

class EventRegistration {
    private ArrayList<Participant<Integer>> mainList = new ArrayList<>();
    private LinkedList<Participant<Integer>> waitingList = new LinkedList<>();
    private HashSet<Integer> rollSet = new HashSet<>();
    private final int MAX = 3;

    void register(Participant<Integer> p) {
        if (rollSet.contains(p.rollNumber)) {
            System.out.println("Duplicate roll number: " + p.rollNumber);
            return;
        }
        if (mainList.size() < MAX) mainList.add(p);
        else waitingList.add(p);
        rollSet.add(p.rollNumber);
    }

    void cancel(int roll) {
        boolean removed = mainList.removeIf(p -> p.rollNumber == roll);
        if (removed) {
            rollSet.remove(roll);
            if (!waitingList.isEmpty()) {
                Participant<Integer> next = waitingList.poll();
                mainList.add(next);
                System.out.println("Moved from waiting: " + next);
            }
        } else System.out.println("Roll not found: " + roll);
    }

    void display() {
        System.out.println("\nRegistered:");
        mainList.forEach(System.out::println);
        System.out.println("\nWaiting List:");
        waitingList.forEach(System.out::println);
    }
}

public class Main {
    public static void main(String[] args) {
        EventRegistration e = new EventRegistration();
        e.register(new Participant<>(101, "Amit", "CSE"));
        e.register(new Participant<>(102, "Neha", "ECE"));
        e.register(new Participant<>(103, "Sid", "ME"));
        e.register(new Participant<>(104, "Simran", "CSE"));
        e.display();
        e.cancel(102);
        e.display();
    }
}

