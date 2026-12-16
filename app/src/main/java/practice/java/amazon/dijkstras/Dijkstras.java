package practice.java.amazon.dijkstras;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

record Edge(int destination, int weight) {
}

class Node {
    final int id;
    final List<Edge> outgoingEdges = new ArrayList<>();
    int shortestDistance = Integer.MAX_VALUE;

    Node(int id) {
        this.id = id;
    }

}

public class Dijkstras {

    public int shortestRoute(
            int n,
            int[][] routes,
            int start,
            int destination) {
        // 1. Build the directed, weighted graph
        List<Node> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new Node(i));
        }

        for (int[] route : routes) {
            int source = route[0];
            int target = route[1];
            int weight = route[2];

            graph.get(source).outgoingEdges.add(
                    new Edge(target, weight));
        }

        // 2. Initialize starting distance
        graph.get(start).shortestDistance = 0;

        // 3. Min-heap: [nodeId, totalDistance]
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                Comparator.comparingInt(a -> a[1]));

        pq.offer(new int[] { start, 0 });

        // 4. Visited set
        Set<Integer> visited = new HashSet<>();

        // 5. Dijkstra's algorithm
        while (!pq.isEmpty()) {
            int[] entry = pq.poll();
            int nodeId = entry[0];
            int distance = entry[1];

            if (visited.contains(nodeId)) {
                continue;
            }
            visited.add(nodeId);

            // Destination reached with minimum possible cost
            if (nodeId == destination) {
                return distance;
            }

            Node current = graph.get(nodeId);

            // Explore outgoing edges
            for (Edge edge : current.outgoingEdges) {
                int neighborId = edge.destination();

                if (visited.contains(neighborId)) {
                    continue;
                }

                int newDistance = distance + edge.weight();
                Node neighbor = graph.get(neighborId);

                // Relax the edge
                if (newDistance < neighbor.shortestDistance) {
                    neighbor.shortestDistance = newDistance;

                    pq.offer(new int[] {
                            neighborId,
                            newDistance
                    });
                }
            }
        }

        // Destination unreachable
        return -1;
    }
}
