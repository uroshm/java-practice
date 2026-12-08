package practice.java.google.teleporter;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
class TeleporationProblem {
    private final int N; // number of teleporters;
    private final Set<Integer> broken;
    private final int start;
    private final int end;
    private final int[][] connections;

    @Getter
    private List<Integer> path;

    int getMinTeleportations() {
        if (N <= 0 || broken.contains(start) || broken.contains(end))
            return -1;

        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new ArrayDeque<>();

        queue.add(start);
        visited.add(start);
        int numTeleporations = 0;

        while (!queue.isEmpty()) {
            numTeleporations++;
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                var teleporter = queue.poll();
                for (var neighbor : connections[teleporter]) {
                    if (!visited.contains(neighbor) && !broken.contains(neighbor)) {
                        if (neighbor == end) {
                            return numTeleporations;
                        }

                        queue.add(neighbor);
                        visited.add(neighbor);
                    }
                }
            }
        }

        return -1;
    }
}
