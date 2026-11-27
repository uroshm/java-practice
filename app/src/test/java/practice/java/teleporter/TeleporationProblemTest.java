package practice.java.teleporter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;
import org.junit.jupiter.api.Test;

public class TeleporationProblemTest {

    @Test
    void teleporterSimple() {
        var teleportationProblem =
                new TeleporationProblem(3, Set.of(), 0, 2, new int[][] {{1}, {2}, {}});

        assertEquals(2, teleportationProblem.getMinTeleportations());
    }

    @Test
    void teleporter1() {
        var teleportationProblem =
                new TeleporationProblem(
                        7,
                        Set.of(5),
                        1,
                        6,
                        new int[][] {{6}, {2, 5}, {1, 3, 4, 5}, {1, 4, 5}, {6}, {6}, {0}});

        assertEquals(3, teleportationProblem.getMinTeleportations());
    }
}

/*
 * connections:
 * 0: [6]
 * 1: [2, 5]
 * 2: [1, 3, 4, 5]
 * 3: [1, 4, 5]
 * 4: [6]
 * 5: [6]
 * 6: [0]
 *
 * broken = {5}
 *
 * start 1
 * end 6
 */

/*
 * N = 4;
 * connections = new int[][] {
 * {1, 2},
 * {3},
 * {},
 * {}
 * };
 * broken = Set.of();
 * start = 0;
 * end = 3;
 */

/*
 * Issues: I never check for an empty connection {}
 * 1, 2
 *
 */
