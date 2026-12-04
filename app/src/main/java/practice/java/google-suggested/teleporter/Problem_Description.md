## Problem as given

In the year 2137 humans colonized other planets and discovered teleportation. Now every major city, colony and space station has a teleporter. 
You can instantaneously travel between teleporters that share a connection. However, some teleporters have become defective and if you travel there you can be "lost" forever.
Your task is to find the minimum number of teleportations needed to go from teleporter A to B avoiding the broken teleporters.

Input (you can propose your own types for the input parameters):

N - Number of teleporters (identified by consecutive numbers from 0 to N-1)
Connections[][] - Connections[x] is a list of teleporters directly reachable from teleporter "x"
Broken - the set of broken teleporters
Starting teleporter
Destination teleporter

No. teleporters: 7
Connections:
0: [6]
1: [2, 5]
2: [1, 3, 4, 5]
3: [1, 4, 5]
4: [6]
5: [6]
6: [0]
Broken: {5}
Start: 1
Destination: 6


## Proposed Solution

``` java
int getMinNumberofTeleportations(Connections[][] connections, Integer source, Integer destination, Set<Integer> broken) {

  if(N == 0) return 0;
  int numberOfTransportations = 0;
  Queue<Integer> queue = new ArrayDeque<>();
  queue.add(source);
  int minPath = numberOfTransportations;
  Set<Connection> visited = new HashSet<Connection>();
  
  while(!queue.isEmpty()) {
    var node = queue.poll();
    if(node == destination) {
      minPath = Math.min(minPath,numberOfTransporations);
      return minPath;
    }
    
    for(var neighbor : connections[node]) {
      if(!broken.contains(neighbor)) {
        queue.add(neighbor);
      }
    }
    numberOfTransportations++;
  }
  
  return numberOfTransportations;

}
```
// time complexity: n^2


## Follow up and discussion

Our brilliant technicians found a way to retrieve all the people and cargo "lost" while teleporting.
The process is completely safe, however, it can take a significant amount of time to do so (~day).
Given that, find a path from teleporter A to B that goes through the minimum number of broken teleporters.
Since teleporting to a fully working teleporter takes no time, return only the number of broken teleporters on the path.

Example

No. teleporters: 7
Connections:
0: [6]
1: [5] // previously [2,5]
2: [1, 3, 4, 5]
3: [1, 4, 5]
4: [6]
5: [6]
6: [0]
Broken: {5}
Start: 1
Destination: 6

Optimal path has 3 teleportations: 1 -> 2 -> 4 -> 6
Broken teleporters in optimal path: 0
  
 // storing visited
 // storing previous paths with their costs
 // time complexity: n^2, space complexity would change