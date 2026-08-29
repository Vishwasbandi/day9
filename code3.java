package d9;

import java.util.PriorityQueue;

public class code3 {

    static class Patient {
        String name;
        int priority;

        Patient(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }
    }

    public static void main(String[] args) {

        PriorityQueue<Patient> queue =
                new PriorityQueue<>((p1, p2) -> p1.priority - p2.priority);

        queue.add(new Patient("yash", 2));
        queue.add(new Patient("hush", 3));
        queue.add(new Patient("nosh", 5));
        queue.add(new Patient("nook", 8));
        queue.add(new Patient("nanu", 1));

        while (!queue.isEmpty()) {
            Patient p = queue.poll();
            System.out.println(p.name + " - priority " + p.priority);
        }
    }

}
