import java.util.*;

public class BreadthFS {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[][] graph = {
            {"a1", "a2", "a3"},
            {"a2", "a4", "a5"},
            {"a3", "a6"},
            {"a4", "a7"},
            {"a5", "a8"},
            {"a6"},
            {"a7"},
            {"a8"}
        };

        System.out.print("Masukkan node tujuan: ");
        String goal = input.nextLine();

        BFS("a1", goal, graph);
    }

    public static void BFS(String start, String goal, String[][] graph) {
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.println("Mengunjungi: " + current);

            if (current.equals(goal)) {
                System.out.println(" Node " + goal + " ditemukan!");
                return;
            }

            for (String[] row : graph) {
                if (row[0].equals(current)) {
                    for (int i = 1; i < row.length; i++) {
                        if (!visited.contains(row[i])) {
                            visited.add(row[i]);
                            queue.add(row[i]);
                        }
                    }
                }
            }
        }

        System.out.println("Node " + goal + " tidak ditemukan.");
    }
}
