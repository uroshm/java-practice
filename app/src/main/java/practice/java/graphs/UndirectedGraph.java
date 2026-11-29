package practice.java.graphs;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class UndirectedGraph {

    boolean hasCycle(
            int node, int parent, Map<Integer, List<Integer>> graph, Set<Integer> visited) {
        visited.add(node);
        for (int neighbor : graph.get(node)) {
            if (neighbor == parent)
                continue;

            if (visited.contains(neighbor))
                return true;

            if (hasCycle(neighbor, node, graph, visited))
                return true;
        }

        return false;
    }

    boolean hasAnyCycle(Map<Integer, List<Integer>> graph) {
        Set<Integer> visited = new HashSet<>();

        for (int node : graph.keySet()) {
            if (!visited.contains(node)) {
                var currentHasCycle = hasCycle(node, -1, graph, visited);

                if (currentHasCycle) {
                    return true;
                }
            }
        }

        return false;
    }
}
