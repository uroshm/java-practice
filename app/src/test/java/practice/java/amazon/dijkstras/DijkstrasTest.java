package practice.java.amazon.dijkstras;

import org.junit.jupiter.api.Test;

class DijkstrasTest {

    @Test
    void test1() {
        Dijkstras d = new Dijkstras();
        int n = 5;

        int[][] routes = {
                { 0, 1, 4 },
                { 0, 2, 1 },
                { 2, 1, 2 },
                { 1, 3, 1 },
                { 2, 3, 5 },
                { 3, 4, 3 }
        };

        int start = 0;
        int destination = 4;

        d.shortestRoute(n, routes, start, destination);
    }

}
