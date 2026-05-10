import java.util.*;

class Edge {
    String target;
    int weight;

    public Edge(String target, int weight) {
        this.target = target;
        this.weight = weight;
    }
}

public class GraphAlgorithms {

    // ---------- GRAPH FOR DFS & BFS ----------
    private Map<String, List<String>> graph = new HashMap<>();

    // ---------- GRAPH FOR DIJKSTRA ----------
    private Map<String, List<Edge>> weightedGraph = new HashMap<>();

    public GraphAlgorithms() {

        // ----- DFS / BFS Graph -----
        graph.put("A", Arrays.asList("C", "B", "D"));
        graph.put("B", Arrays.asList("A", "C", "E", "G"));
        graph.put("C", Arrays.asList("A", "B", "D"));
        graph.put("D", Arrays.asList("C", "A"));
        graph.put("E", Arrays.asList("G", "F", "B"));
        graph.put("F", Arrays.asList("G", "E"));
        graph.put("G", Arrays.asList("F", "B"));

        // ----- Dijkstra Graph -----
        weightedGraph.put("Glasgow", Arrays.asList(
                new Edge("Stirling", 50),
                new Edge("Edinburgh", 70)
        ));

        weightedGraph.put("Stirling", Arrays.asList(
                new Edge("Glasgow", 50),
                new Edge("Edinburgh", 50),
                new Edge("Perth", 40)
        ));

        weightedGraph.put("Edinburgh", Arrays.asList(
                new Edge("Glasgow", 70),
                new Edge("Stirling", 50),
                new Edge("Perth", 100)
        ));

        weightedGraph.put("Perth", Arrays.asList(
                new Edge("Stirling", 40),
                new Edge("Edinburgh", 100),
                new Edge("Dundee", 60)
        ));

        weightedGraph.put("Dundee", Arrays.asList(
                new Edge("Perth", 60)
        ));
    }

    // ================= DFS =================
    public void dfs(String start) {

        Set<String> visited = new HashSet<>();

        System.out.print("DFS Order: ");
        dfsRecursive(start, visited);
        System.out.println();
    }

    private void dfsRecursive(String node, Set<String> visited) {

        visited.add(node);
        System.out.print(node + " ");

        for (String neighbor : graph.get(node)) {

            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited);
            }
        }
    }

    // ================= BFS =================
    public void bfs(String start) {

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        System.out.print("BFS Order: ");

        while (!queue.isEmpty()) {

            String node = queue.poll();
            System.out.print(node + " ");

            for (String neighbor : graph.get(node)) {

                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        System.out.println();
    }

    // ================= DIJKSTRA =================
    public void dijkstra(String start) {

        Map<String, Integer> distance = new HashMap<>();

        for (String city : weightedGraph.keySet()) {
            distance.put(city, Integer.MAX_VALUE);
        }

        distance.put(start, 0);

        PriorityQueue<String> pq =
                new PriorityQueue<>(Comparator.comparingInt(distance::get));

        pq.add(start);

        while (!pq.isEmpty()) {

            String current = pq.poll();

            for (Edge edge : weightedGraph.get(current)) {

                int newDist = distance.get(current) + edge.weight;

                if (newDist < distance.get(edge.target)) {

                    distance.put(edge.target, newDist);
                    pq.add(edge.target);
                }
            }
        }

        System.out.println("\nShortest distances from " + start + ":");

        for (String city : distance.keySet()) {
            System.out.println(city + " : " + distance.get(city));
        }
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        GraphAlgorithms g = new GraphAlgorithms();

        // Task 3
        g.dfs("A");
        g.bfs("A");

        // Task 5
        g.dijkstra("Edinburgh");
    }
}