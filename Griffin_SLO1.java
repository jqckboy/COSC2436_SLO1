import java.util.PriorityQueue;
import java.util.HashSet;
import java.util.Set;

public class Griffin_SLO1 {

    public static void main(String[] args) {

        // ------------------------------
        // Create Two Priority Queues
        // ------------------------------
        PriorityQueue<String> queue1 = new PriorityQueue<String>();
        PriorityQueue<String> queue2 = new PriorityQueue<String>();

        // Add required names
        String[] q1Names = {"George", "Jim", "John", "Blake", "Kevin", "Michael", "Walter", "Angel"};
        String[] q2Names = {"George", "Katie", "Kevin", "Michelle", "Ryan", "Angel"};

        for (int i = 0; i < q1Names.length; i++) {
            queue1.add(q1Names[i]);
        }
        for (int i = 0; i < q2Names.length; i++) {
            queue2.add(q2Names[i]);
        }

        // ------------------------------
        // UNION (no duplicates)
        // ------------------------------
        Set<String> union = new HashSet<String>(queue1);
        union.addAll(queue2);

        // ------------------------------
        // DIFFERENCE (elements in queue1 NOT in queue2)
        // ------------------------------
        Set<String> difference = new HashSet<String>(queue1);
        difference.removeAll(queue2);

        // ------------------------------
        // INTERSECTION (elements shared by both)
        // ------------------------------
        Set<String> intersection = new HashSet<String>(queue1);
        intersection.retainAll(queue2);

        // ------------------------------
        // OUTPUT RESULTS
        // ------------------------------
        System.out.println("----- PRIORITY QUEUE #1 -----");
        System.out.println(queue1);

        System.out.println("\n----- PRIORITY QUEUE #2 -----");
        System.out.println(queue2);

        System.out.println("\n----- UNION -----");
        System.out.println(union);

        System.out.println("\n----- DIFFERENCE (Queue1 - Queue2) -----");
        System.out.println(difference);

        System.out.println("\n----- INTERSECTION -----");
        System.out.println(intersection);
    }
}


