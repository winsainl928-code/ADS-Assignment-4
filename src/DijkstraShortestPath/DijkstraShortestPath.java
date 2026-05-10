package DijkstraShortestPath;

import java.util.*;

public class DijkstraShortestPath {


    static class Edge {
        String target;
        int weight;
        public Edge(String target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }


    static class Node implements Comparable<Node> {
        String name;
        int distance;
        public Node(String name, int distance) {
            this.name = name;
            this.distance = distance;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.distance, other.distance);
        }
    }

    private Map<String, List<Edge>> graph = new HashMap<>();


    public void addEdge(String source, String target, int weight) {
        graph.putIfAbsent(source, new ArrayList<>());
        graph.putIfAbsent(target, new ArrayList<>());
        graph.get(source).add(new Edge(target, weight));
        graph.get(target).add(new Edge(source, weight));
    }

    public void findShortestPath(String start, String end) {
        PriorityQueue<Node> pq = new PriorityQueue<>();
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();

        for (String vertex : graph.keySet()) {
            distances.put(vertex, Integer.MAX_VALUE);
        }

        distances.put(start, 0);
        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();

            if (current.name.equals(end)) break;

            if (current.distance > distances.get(current.name)) continue;

            for (Edge edge : graph.getOrDefault(current.name, new ArrayList<>())) {
                int newDist = distances.get(current.name) + edge.weight;
                if (newDist < distances.get(edge.target)) {
                    distances.put(edge.target, newDist);
                    previous.put(edge.target, current.name);
                    pq.add(new Node(edge.target, newDist));
                }
            }
        }


        List<String> path = new ArrayList<>();
        String step = end;
        while (step != null) {
            path.add(step);
            step = previous.get(step);
        }
        Collections.reverse(path);

        System.out.println("Shortest path from " + start + " to " + end + ":");
        System.out.println(String.join(" -> ", path));
        System.out.println("Total distance: " + distances.get(end));
    }

    public static void main(String[] args) {
        DijkstraShortestPath dsp = new DijkstraShortestPath();


        dsp.addEdge("Glasgow", "Stirling", 50);
        dsp.addEdge("Glasgow", "Edinburgh", 70);
        dsp.addEdge("Stirling", "Edinburgh", 50);
        dsp.addEdge("Stirling", "Perth", 40);
        dsp.addEdge("Edinburgh", "Perth", 100);
        dsp.addEdge("Perth", "Dundee", 60);

        dsp.findShortestPath("Edinburgh", "Dundee");
    }
}