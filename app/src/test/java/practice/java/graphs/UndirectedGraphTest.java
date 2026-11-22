package practice.java.graphs;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class UndirectedGraphTest {

    private final UndirectedGraph undirectedGraph = new UndirectedGraph();

    @Test
    void shouldDetectCycle() {
        // Triangle: 0 -- 1 -- 2 -- 0
        Map<Integer, List<Integer>> graph =
                Map.of(
                        0, List.of(1, 2),
                        1, List.of(0, 2),
                        2, List.of(0, 1));

        boolean result = undirectedGraph.hasCycle(0, -1, graph, new HashSet<>());

        assertTrue(result);
    }

    @Test
    void shouldNotDetectCycle() {
        // Chain: 0 -- 1 -- 2 -- 3
        Map<Integer, List<Integer>> graph =
                Map.of(
                        0, List.of(1),
                        1, List.of(0, 2),
                        2, List.of(1, 3),
                        3, List.of(2));

        boolean result = undirectedGraph.hasCycle(0, -1, graph, new HashSet<>());

        assertFalse(result);
    }

    @Test
    void shouldNotDetectCycleForSingleNode() {
        Map<Integer, List<Integer>> graph = Map.of(0, List.of());

        boolean result = undirectedGraph.hasCycle(0, -1, graph, new HashSet<>());

        assertFalse(result);
    }

    @Test
    void shouldDetectCycleInDisconnectedGraph() {
        // Component 1: 0 -- 1 -- 2 (no cycle)
        // Component 2: 3 -- 4 -- 5 -- 3 (cycle)

        Map<Integer, List<Integer>> graph =
                Map.of(
                        0, List.of(1),
                        1, List.of(0, 2),
                        2, List.of(1),
                        3, List.of(4, 5),
                        4, List.of(3, 5),
                        5, List.of(3, 4));

        assertTrue(undirectedGraph.hasAnyCycle(graph));
    }
}
